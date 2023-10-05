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
 * 类的作用：这是一个自定义的队列类，用于去自己实现队列里的一些常用方法
 * 队列的实现：使用单向环形链表的方法去实现这个队列
 * 队列的一些方法：offer()-插入队列尾部的方法 pool()-找到并删除队列的头 peek()-找到不删除队列的头 isEmpty()-判断队列是否为空
 * */
public class My_Queue<E> implements Iterable<E> {


    private class Node<E> {//这是一个节点类
        E val;//节点的数据域
        Node<E> next;//节点的指针域

        public Node(E val, Node<E> next) {
            this.val = val;
            this.next = next;
        }
    }

    Node<E> head = new Node<>(null, null);//这是头指针，指向队列的头部
    Node<E> tail = head;//这是尾指针，指向队列的尾部

    //使用该构造方法，让头节点的指针域指向自己，以此进行初始化
    public My_Queue() {
        tail.next = head;
    }

    /*
     * 方法作用：将参数的元素，插入到队列的尾部
     * 参数1：要插入的元素
     * return：如果插入成功，则return true 否则 return false(当然使用链表实现的队列插入方法一定是true，数组有最大限制才会因为插入失败
     * ---return false)
     * 方法实现：修改三个指针的指向即可，1.将尾指针指向的节点的指针域指向该值创建的节点 2.将该值创建的节点的指针域，指向头节点即可
     * ---3.更新尾指针的指向
     * */
    public boolean offer(E val) {
        //1.创建这个要插入队列的节点，并让其的指针域指向队列的头部
        Node<E> offerVal = new Node<>(val, head);
        //2.让尾指针指向的节点的指针域指向该节点
        tail.next = offerVal;
        //3.更新尾指针
        tail = offerVal;
        return true;

    }

    /*
     * 方法作用：return队列中头部的元素，并删除该元素
     * 参数：无参数
     * return：当前队列中的头元素，如果队列为空，那么return null
     * 方法实现：1.head指针指向的头节点的指针域就是队列的头元素，要先进行保存，以便后续的return
     * ---2.将head指针的指针域指向队列中的第二个节点
     * ---3.return 原来保留的那个头元素
     * */
    public E pool() {
        if (isEmpty()) {//处理队列为空的情况
            return null;
        }
        Node<E> first = head.next;//保留队列的头元素
        head.next = first.next;//将头节点的指针域修改为队列的第二个元素
        return first.val;
    }

    /*
     * 方法作用：return队列中的头部元素，但是不删除该元素
     * 参数：无
     * return：如果队列为空，那么return null，否则，return 当前队列中的头元素
     * 方法实现：直接return head指针指向头节点的指针域的指向
     * */
    public E peek() {
        if (isEmpty()) {//处理队列为空的情况
            return null;
        }
        return head.next.val;
    }

    /*
     * 方法的作用：判断队列是否为空
     * 参数：无
     * return：如果队列为空return true 否则 return false
     * 方法实现：队列为空的条件就是tail指针和head指针的指向是同一个节点-头节点，所以，可以根据判断head指针和tail
     * ---指针的指向是否相同，判断队列是否为空
     * */
    public boolean isEmpty() {
        return head == tail;
    }

    @Override
    public Iterator<E> iterator() {//遍历队列的方法
        return new Iterator<E>() {
            Node<E> p = head.next;

            @Override
            public boolean hasNext() {
                return p != head;
            }

            @Override
            public E next() {
                E val = p.val;
                p = p.next;
                return val;
            }
        };
    }

    public static void main(String[] args) {
        My_Queue queue = new My_Queue();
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
