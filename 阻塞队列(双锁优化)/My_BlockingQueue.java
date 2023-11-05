import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-05
 * Time: 17:15
 */
/*
 * 阻塞队列的实现 - 双锁优化
 * ================================================================================
 * 为什么要使用双锁对原单锁的阻塞队列进行优化呢？
 * ---因为，在单锁实现的阻塞队列中，offer和poll方法都使用一把锁进行实现，那么如果我想要同时进行offer向队列的队尾插入元素
 * ---poll把队列的队头元素，删除并返回，那么由于只有一把锁的缘故，该思想是不可能同时进行的，所以，我们才需要使用两把锁
 * ---对offer方法和poll方法分别上锁
 * ======================================================================================
 * 使用双锁的情况下又会出现哪些情况呢？
 * 1.因为使用了双锁，而每一把锁只能限制该方法的进出，又因为，size++和size--，这句代码的底层是分为三步进行的
 * ---所以，如果offer方法和poll方法同时进行，那么size变量有可能会发生错误
 * 2.由于使用了双锁，而且signal()唤醒线程方法需要和本身的锁配对使用，像在offer方法中如果调用headWaits.signal()方法，
 * ---但是开头的上锁是tailWaits对象，那么就会出现问题，因此，在调用signal之前要使用配对的锁上锁，之后要使用配对的锁开锁
 * 3.会出现死锁情况：当offer方法和poll方法同时进行的时候，offer方法中先使用tailWaits上锁，然后去找headWaits锁
 * ---poll方法中会给headWaits上锁，然后去找tailWaits上锁，那么此时就会导致程序卡死，死锁的状态
 * 4.当把signal唤醒机制放在和其他锁同级的关系的时候，又会出现单锁的主要情况，offer方法和poll方法可能会无法同时进行
 * ---解决办法 - 尽最大可能的让同时抢夺cpu的线程最少
 * ========================================================================================
 * 如何修正在双锁的情况下size变量的安全性问题呢？
 * 1.使用到的类：AtomicInteger - 原子整数
 * 2.AtomicInteger中使用到的方法：
 * (1).get() - 可以获取到AtomicInteger对象的数值
 * (2).getAndIncrement() - 可以将AtomicInteger对象获取并做自增操作，具有线程安全
 * (3).getAndDecrement() - 获取AtomicInteger对象的数值并做自减操作
 * =============================================================================================
 * 如果修正出现死锁的情况呢？
 * ---将各个方法的signal唤醒方法放在前一个锁在开锁的方法后面，设计成同级的关系即可。
 * ==============================================================================================
 * 如何修正双锁的情况下，单锁出现的不能同时offer和poll调用的情况？ - 如何尽可能的让同时抢夺cpu的线程最少？
 * 1.offer这边:
 * (1).队列从0变为有的情况：给定一个变量c记录在size++自增前的size变量的大小，当c的值==0的时候，此时也就是队列从0变为有的情况
 * ---可以去唤醒poll方法的锁，也就是headWaits锁
 * (2).队列在自增前+1还是不满的情况：可以去唤醒offer，也就是tailWaits锁，让其继续插入元素
 * 2.poll这边：
 * (1).队列在自增前还是>1的情况：说明队列中还有多个元素，可以继续唤醒poll锁，也就是headWaits锁，删除元素
 * (2).队列在自增前是满的情况，说明此时队列剩下一个空间，那么可以唤醒offer锁，也就是tailWaits锁，插入元素
 * */
@SuppressWarnings("all")
public class My_BlockingQueue<E> {
    private E[] array;//队列底层的数组
    private int head;//队头指针
    private int tail;//队尾指针
    private AtomicInteger size;//有效元素的个数 - 具有线程安全
    private ReentrantLock headLock = new ReentrantLock();//队头锁
    private Condition headWaits = headLock.newCondition();//队头阻塞集合
    private ReentrantLock tailLock = new ReentrantLock();//队尾锁
    private Condition tailWaits = tailLock.newCondition();//队尾阻塞集合
    private E e;//poll方法return的变量
    private int c;//size自增或者自减前的值
    /*
     * 构造方法：初始化队列底层的数组
     * */

    public My_BlockingQueue(int captaity) {
        array = (E[]) new Object[captaity];
    }

    /*
     * =======================================================================
     * 方法作用：判断队列是否为满
     * */
    public boolean isFull() {
        return size.get() == array.length;
    }

    /*
     * =======================================================================
     * 方法作用：判断队列是否为空
     * */
    public boolean isEmpty() {
        return size.get() == 0;
    }

    /*
     * ======================================================================
     * 方法作用：向阻塞队列的队列尾部插入元素
     * 参数：要插入队列尾部的元素
     * return：无返回值
     * 方法实现：
     * 1.首先，调用ReentrantLock对象的lock()方法，将整个方法体进行包裹
     * 2.再调用ReentrantLock对象的unLock()方法，作为整个方法的最后一行代码
     * 3.然后，开始在lock()和unLock()代码的中间实现offer方法
     * 4.首先，循环判断队列是否为满，如果队列为满，那么调用队尾阻塞集合的await()方法，让当前线程去阻塞集合中等待
     * ---注意：为什么要循环判断队列是否为满，因为如果当前线程正在阻塞集合中等待，启用另一个前程，poll()删除队列
     * ---中的元素，此时，恰好有其他线程抢到cpu调用offer()方法又把队列给填满了，但是此时，原来等待的线程还以为
     * ---队列不为满，直接就添加进去元素，那么一定会出现错误，所以，我希望每次进程被唤醒的时候，可以再检测一遍队列是否为满
     * 5.然后，如果队列不为满，那么直接将元素插入到tail索引的位置上，并让tail++，此时要判断一个tail++是否等于队列的最大长度
     * ---如果等于队列的最大长度，那么就将tail指针赋值为0(为什么？因为下一次插入的时候是一定会把队头元素删去的)
     * 6.其次，保证一下size变量的正确性
     * 7.最后，队列成功的向尾部插入元素，那么我们将使用headWaits调用signal()方法去唤醒删除元素正在等待的线程
     * */
    public void offer(E temle) throws InterruptedException {
        tailLock.lockInterruptibly();//上锁
        try {
            while (isFull()) {
                tailWaits.await();//等待
            }
            array[tail] = temle;//赋值
            if (++tail == array.length) {
                tail = 0;//重赋值
            }
            c = size.getAndIncrement();//确保正确性
            if (c + 1 < array.length) {
                tailWaits.signal();
            }

        } finally {
            tailLock.unlock();//开锁
        }
        if (c == 0) {
            headLock.lockInterruptibly();
            try {
                headWaits.signal();//唤醒调用poll()方法时，队列为空的时候的进程
            } finally {
                headLock.unlock();
            }
        }
    }

    /*
     * ======================================================================
     * 方法作用：向阻塞队列的队列尾部插入元素
     * 参数1：要插入队列尾部的元素
     * 参数2：当队列为满的时候，此进程会进入阻塞状态，此参数就是阻塞状态下最高的等待时间
     * return：当阻塞状态下的进程等待的时间超过参数2的时候，那么return fasle 否则，return true
     * 方法实现：相对于上述的offer方法，此方法多了一个能限制阻塞状态下的进程最高等待的时间，
     * ---通过调用awaitNanos()方法，可以给定一个当前线程的等待时间，并返回该线程剩余的等待时间
     * */
    public boolean offer(E temle, long timeOut) throws InterruptedException {
        tailLock.lockInterruptibly();//上锁
        try {
            long t = TimeUnit.MICROSECONDS.toNanos(timeOut);//将微妙转换为纳秒
            while (isFull()) {

                if (t <= 0) {
                    return false;
                }
                t = tailWaits.awaitNanos(t);//等待的时间
            }
            array[tail] = temle;//赋值
            if (++tail == array.length) {
                tail = 0;//重赋值
            }
            c = size.getAndIncrement();//确保正确性
            if (c + 1 < array.length) {
                tailWaits.signal();
            }

        } finally {
            tailLock.unlock();//开锁
        }
        if (c == 0) {
            headLock.lockInterruptibly();
            try {
                headWaits.signal();//唤醒调用poll()方法时，队列为空的时候的进程
            } finally {
                headLock.unlock();
            }
        }
        return true;
    }

    /*
     * ======================================================================
     * 方法作用：向阻塞队列的队列尾部插入元素
     * 参数：无
     * return：队头的元素
     * 方法实现：
     * 1.首先，调用ReentrantLock对象的lock()方法，将整个方法体进行包裹
     * 2.再调用ReentrantLock对象的unLock()方法，作为整个方法的最后一行代码
     * 3.然后，开始在lock()和unLock()代码的中间实现offer方法
     * 4.首先，循环判断队列是否为满，如果队列为满，那么调用队尾阻塞集合的await()方法，让当前线程去阻塞集合中等待
     * ---注意：为什么要循环判断队列是否为满，因为如果当前线程正在阻塞集合中等待，启用另一个前程，poll()删除队列
     * ---中的元素，此时，恰好有其他线程抢到cpu调用offer()方法又把队列给填满了，但是此时，原来等待的线程还以为
     * ---队列不为满，直接就添加进去元素，那么一定会出现错误，所以，我希望每次进程被唤醒的时候，可以再检测一遍队列是否为满
     * 5.然后，如果队列不为满，那么直接将元素插入到tail索引的位置上，并让tail++，此时要判断一个tail++是否等于队列的最大长度
     * ---如果等于队列的最大长度，那么就将tail指针赋值为0(为什么？因为下一次插入的时候是一定会把队头元素删去的)
     * 6.其次，保证一下size变量的正确性
     * 7.最后，队列成功的向尾部插入元素，那么我们将使用headWaits调用signal()方法去唤醒删除元素正在等待的线程
     * */
    public E poll() throws InterruptedException {
        headLock.lockInterruptibly();//上锁
        try {
            while (isEmpty()) {
                headWaits.await();
            }
            e = array[head];
            array[head] = null;
            if (++head == array.length) {
                head = 0;
            }
            c = size.getAndDecrement();
            if (c > 1) {
                headWaits.signal();
            }

        } finally {
            headLock.unlock();//开锁
        }
        if (c == array.length) {
            try {
                tailLock.lockInterruptibly();
                tailLock.unlock();
            } finally {
                tailWaits.signal();
            }
        }
        return e;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        for (int i = -1; i <= array.length; i++) {
            if (i == -1) {
                sb.append("[");
            } else if (i == array.length) {
                sb.append("]");
            } else {
                sb.append(array[i] + " ");
            }
        }
        return sb.toString();
    }
}

