import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-23
 * Time: 13:26
 */
/*
 * 双端队列的实现： - 底层基于双向环形链表
 * ====================================================================
 * 双端队列具有的方法：
 * 1.offerFirst() - 向队列的首部插入元素
 * 2.offerLast() - 向队列的尾部插入元素
 * 3.pollFirst() - 出队并删除首部的元素
 * 4.pollLast() - 出队并删除尾部的元素
 * 5.peekFirst() - 出队但不删除首部的元素
 * 6.peekLast() - 出队但不删除尾部的元素
 * 7.判断双端队列是否为空
 * 8.判断双端队列是否为满
 * =====================================================================
 * */
@SuppressWarnings("all")
public class LinkedListDqueue<E> implements Iterable<E> {
    private Node head = null;//头节点
    private int capity = Integer.MAX_VALUE;//队列的容量,如果不指定就是int的最大值
    private int size;//队列中有效元素的个数

    /*
    ================================================================================================
     * 方法作用：双端队列的构造方法，在创建双端队列构造方法的时候，自动的去创建底层其双向环形链表
     * */
    public LinkedListDqueue() {
        head = new Node(null, null, null);//初始化头结点
        head.next = head;//构造环形链表1
        head.prev = head;
    }

    /*
    ================================================================================================
     * 方法作用：双向链表的结点类
     * */
    static class Node<E> {
        E val;//数据域
        Node prev;//前指针域
        Node next;//后指针域

        public Node(E val, Node prev, Node next) {//构造方法
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }


    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node p = head.next;//让p去指向首元结点

            @Override
            public boolean hasNext() {
                return p != head;
            }

            @Override
            public E next() {
                E val = (E) p.val;
                p = p.next;
                return val;
            }
        };
    }

    public static void main(String[] args) {

    }


}
