import java.util.Arrays;
import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-05
 * Time: 14:46
 */
/*
 *该方法主要是对，队空和队满的情况进行了优化-不需要再为数组开辟额外的空间
 * 1.使用size变量，记录数组中有效元素的个数，如果有效元素是0那么队列为空，如果有效元素==数组的长度，那么数组为满
 * 2.另外要注意的是，插入元素和删除，要维护有效元素个数的正确性
 * */
public class My_Queue<E> implements Iterable<E> {
    int head = 0;//头指针
    int tail = 0;//尾指针
    E[] array;//环形数组
    int size = 0;//数组中有效元素的个数

    public My_Queue(int capacity) {//构造方法确定容量
        array = (E[]) new Object[capacity];//构造的环形数组长度要比要求的长度+1
    }

    /*
     * 方法作用：向队列的尾部插入元素
     * 参数：要插入的元素
     * return：如果队列没满，则插入成功，return true
     * ---否则，插入失败，return false
     * 方法实现：分为两部：1.因为tail尾指针，就是指向数组中有效数据的尾部，所以，要插入元素的话，直接把元素放在
     * ---tail索引的位置即可，2.插入元素后，tail尾指针要向后移动一位，又因为是环形数组，所以，在这里
     * ---我们采用((tail+1)%数组的长度)来找到下一个位置的索引
     * */
    public boolean offer(E val) {
        if (isFull()) {//处理队列为满的情况
            return false;
        }
        array[tail] = val;//直接将数据给tail位置
        tail = (tail + 1) % array.length;//移动尾指针
        size++;
        return true;
    }

    /*
     * 方法作用：return队列的头元素,并删除该元素
     * 参数：无
     * return：如果队列为空，那么return null 反之，return 队列的头元素，也就是head索引指向的元素
     * 方法实现：直接return head指针指向的元素，并移动head指针
     * */
    public E pool() {
        if (isEmpty()) {//处理队列为空的情况
            return null;
        }
        E val = array[head];
        head = (head + 1) % array.length;
        size--;
        return val;
    }

    /*
     * 方法作用：return队列的头元素,但是不删除该元素
     * 参数：无
     * return：如果队列为空，那么return null 反之，return 队列的头元素，也就是head索引指向的元素
     * 方法实现：直接return head指针指向的元素
     * */
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return array[head];
    }

    /*
     * 方法作用：判断队列是否为空
     * 参数：无
     * return：如果队列为空，那么return true，反之，return false
     * 方法实现：当队列为空的时候，就意味着head指针和tail指针，指向了同一个索引
     * */
    public boolean isEmpty() {
        return size == 0;
    }

    /*
     * 方法作用：判断队列是否满了
     * 参数：无
     * return：如果队列满了则return true反之 return false
     * 方法的实现：因为在实现环形数组的时候，为了区别开队列为空和队列为满的情况，特地的多开辟了一块空间
     * ---这块空间是赋值使用的，仅仅给tail指针使用，当tail指针指向了这块空间，那么它的下一块空间必然是head指针指向的空间
     * ---那么此时，队列为满
     * */
    public boolean isFull() {
        return size == array.length;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int p = head;
            int count = 0;

            @Override
            public boolean hasNext() {
                return count < size;
            }

            @Override
            public E next() {
                E val = array[p];
                p = (p + 1) % array.length;
                count++;
                return val;
            }
        };
    }

    public static void main(String[] args) {
        My_Queue queue = new My_Queue(5);
        System.out.println(queue.offer(1));
        System.out.println(queue.offer(2));
        System.out.println(queue.offer(3));
        System.out.println(queue.offer(4));
        System.out.println(queue.offer(5));
        for (Object o : queue) {
            System.out.print(o + " ");
        }
        System.out.println();
        System.out.println(queue.pool());
        for (Object o : queue) {
            System.out.print(o + " ");
        }
        System.out.println();
        System.out.println(queue.peek());
        for (Object o : queue) {
            System.out.print(o + " ");
        }
    }


}
