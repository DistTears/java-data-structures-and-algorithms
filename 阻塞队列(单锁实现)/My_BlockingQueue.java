import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-05
 * Time: 0:16
 */
/*
 * 阻塞队列的实现 - (基于单锁的实现)
 * =======================================================================
 * 该阻塞队列的实现所使用到的其他类和方法:
 * 1.TimeUtil - 时间类
 * (1).MILLISECONDS.toNanos(毫秒) - 能把毫秒转换为纳秒
 * 2.Condition - 类
 * (1).awaitNanos(long time)方法 -给定一个阻塞状态下最高等待的时间上限，单位是纳秒
 * */
@SuppressWarnings("all")
public class My_BlockingQueue<E> {
    private E[] array;//队列底层的数组
    private int head;//队头指针
    private int tail;//队尾指针
    private int size;//有效元素的个数
    private ReentrantLock lock = new ReentrantLock();//单锁
    private Condition headWaits = lock.newCondition();//队头阻塞集合
    private Condition tailWaits = lock.newCondition();//队尾阻塞集合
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
        return size == array.length;
    }

    /*
     * =======================================================================
     * 方法作用：判断队列是否为空
     * */
    public boolean isEmpty() {
        return size == 0;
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
        lock.lockInterruptibly();//上锁
        try {
            while (isFull()) {
                tailWaits.await();//等待
            }
            array[tail] = temle;//赋值
            if (++tail == array.length) {
                tail = 0;//重赋值
            }
            size++;//确保正确性
            headWaits.signal();//唤醒调用poll()方法时，队列为空的时候的进程
        } finally {
            lock.unlock();//开锁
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
        lock.lockInterruptibly();//上锁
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
            size++;//确保正确性
            headWaits.signal();//唤醒调用poll()方法时，队列为空的时候的进程
            return true;
        } finally {
            lock.unlock();//开锁
        }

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
        lock.lockInterruptibly();//上锁
        try {
            while (isEmpty()) {
                headWaits.await();
            }
            E e = array[head];
            array[head] = null;
            if (++head == array.length) {
                head = 0;
            }
            size--;
            tailWaits.signal();
            return e;
        } finally {
            lock.unlock();//开锁
        }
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
