import java.util.Iterator;
import java.util.LinkedList;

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
    private Node<E> head = null;//头节点
    private int capity = Integer.MAX_VALUE;//队列的容量,如果不指定就是int的最大值
    private int size;//有效元素个数，主要用来判断队列是否为满

    /*
    ================================================================================================
     * 方法作用：双端队列的构造方法，在创建双端队列构造方法的时候，自动的去创建底层其双向环形链表
     * */
    public LinkedListDqueue() {
        head = new Node<>(null, null, null);//初始化头结点
        head.next = head;//构造环形链表1
        head.prev = head;
    }

    public LinkedListDqueue(int capity) {//指定容量
        this.capity = capity;
        head = new Node<>(null, null, null);//初始化头结点
        head.next = head;//构造环形链表1
        head.prev = head;
    }

    /*
    ================================================================================================
     * 方法作用：双向链表的结点类
     * */
    static class Node<E> {
        E val;//数据域
        Node<E> prev;//前指针域
        Node<E> next;//后指针域

        public Node(E val, Node<E> prev, Node<E> next) {//构造方法
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    /*
     * ==============================================================================================
     * 方法作用：判断队列是否为空
     * 参数：无参数
     * return：如果队列为空，那么就return true，否则，return false
     * 方法实现：当队列为空的时候，那么说明头指针的next指针和prev指针指向的还是自己
     * */
    public boolean isEmpty() {

        return head.next == head && head.prev == head;
    }

    /*
     * =================================================================================================
     * 方法作用：判断队列是否为满
     * 参数：无参数
     * return：如果队列为满，那么就return true，否则，return false
     * 方法实现：如果队列中的有效元素size==capity最大容量，那么就说明结点已经满了
     * */
    public boolean isFull() {

        return size == capity;
    }

    /*
     * ============================================================================================
     * 方法作用：向队列的首部插入元素
     * 参数：要插入的元素的值
     * return：是否插入成功，如果插入成功，则return true，否则，return false
     * 方法实现：首先，处理队列满了的情况，如果队列为满，那么return false，并退出虚拟机
     * ---其次，处理队列未满的情况，创建要插入的新结点，并构造方法赋值，让新节点的prev指针
     * ---指向头节点，让新节点的next指针指向原头节点的next指针指向的结点即可
     * ---最后更新头节点next指针的指向和原首元结点的prev指针即可
     * */
    public boolean offerFirst(E temle) {
        if (isFull()) {
            System.out.println("队列为满!");
            return false;
        }
        Node<E> temp = new Node<>(temle, head, head.next);
        head.next.prev = temp;
        head.next = temp;
        size++;//更新个数
        return true;
    }

    /*
     * ============================================================================================
     * 方法作用：向队列的尾部插入元素
     * 参数：要插入的元素的值
     * return：是否插入成功，如果插入成功，则return true，否则，return false
     * 方法实现：首先，处理队列满了的情况，如果队列为满，那么return false，并退出虚拟机
     * ---其次，处理队列未满的情况，创建要插入的新结点，并构造方法赋值，让新节点的prev指针
     * ---指向原头节点的prev指针指向的结点，让新节点的next指针指向头节点
     * ---最后更新头节点的prev指针的指向和原尾结点的next指针即可
     * */
    public boolean offerLast(E temle) {
        if (isFull()) {
            System.out.println("队列为满!");
            return false;
        }
        Node<E> temp = new Node<>(temle, head.prev, head);
        head.prev.next = temp;
        head.prev = temp;

        size++;//更新个数
        return true;
    }

    /*
     * ============================================================================================
     * 方法作用：删除队列头部的元素
     * 参数：无
     * return：被删除结点的值
     * 方法实现：首先，处理队列为空的情况，队列为空，则return false
     * ---其次将头结点的next指针修改为首元结点的next指针的指向
     * ---将头指针的next指针指向的结点的prev指针的指向直接修改成头结点，
     * ---即可将首元结点进行删除，
     * ---要注意的是：记得保留头结点的值，并作出return
     * */
    public E pollFirst() {
        if (isEmpty()) {
            System.out.println("队列为空!");
            System.exit(0);
        }
        E val = head.next.val;
        head.next = head.next.next;
        head.next.prev = head;
        size--;
        return val;
    }

    /*
     * ============================================================================================
     * 方法作用：删除队列尾部的元素
     * 参数：无
     * return：被删除结点的值
     * 方法实现：首先，处理队列为空的情况，队列为空，则return false
     * ---其次将head头节点的prev指针的指向修改成head的prev指针指向结点的prev指针指向的结点
     * ---然后将head头节点的prev指针指向结点的next指针修改为头节点
     * ---要注意的是，保留被删除结点的值
     * */
    public E pollLast() {
        if (isEmpty()) {
            System.out.println("队列为空!");
            System.exit(0);
        }
        E val = head.prev.val;
        head.prev = head.prev.prev;
        head.prev.next = head;
        size--;
        return val;
    }

    /*
     * ============================================================================================
     * 方法作用：返回但不删除队列头部的元素
     * 参数：无
     * return：队列首元结点的值
     * 方法实现：首先，处理队列为空的情况，队列为空，则return false
     * ---然后，直接返回head头节点的next指针指向的结点的值即可
     * */
    public E peekFirst() {
        if (isEmpty()) {
            System.out.println("队列为空!");
            System.exit(0);
        }
        E val = head.next.val;
        return val;
    }

    /*
     * ============================================================================================
     * 方法作用：返回但不删除队列尾部的元素
     * 参数：无
     * return：队列首元结点的值
     * 方法实现：首先，处理队列为空的情况，队列为空，则return false
     * ---然后，直接返回head头节点的prev指针指向的结点的值即可
     * */
    public E peekLast() {
        if (isEmpty()) {
            System.out.println("队列为空!");
            System.exit(0);
        }
        E val = head.prev.val;
        return val;
    }

    /*
     * ===========================================================================================
     * 方法作用：迭代器遍历双端队列
     * */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> p = head.next;//让p去指向首元结点

            @Override
            public boolean hasNext() {
                return p != head;//直到头节点终止遍历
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
        System.out.println("初始化双端队列……");
        LinkedListDqueue<Integer> dqueue = new LinkedListDqueue<>();
        System.out.println("=========================================================");
        System.out.println("向双端队列的队头插入元素1 2 3 4");
        dqueue.offerFirst(1);
        dqueue.offerFirst(2);
        dqueue.offerFirst(3);
        dqueue.offerFirst(4);
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("向双端队列的尾部插入元素 5 6 7 8");
        dqueue.offerLast(5);
        dqueue.offerLast(6);
        dqueue.offerLast(7);
        dqueue.offerLast(8);
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("返回双端队列的头部，但不删除该元素");
        System.out.println(dqueue.peekFirst());
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("返回双端队列的头部，并删除该元素");
        System.out.println(dqueue.pollFirst());
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("返回双端队列的尾部，但不删除该元素");
        System.out.println(dqueue.peekLast());
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("返回双端队列的尾部，并删除该元素");
        System.out.println(dqueue.pollLast());
        System.out.print("打印双端队列：");
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();

    }


}
