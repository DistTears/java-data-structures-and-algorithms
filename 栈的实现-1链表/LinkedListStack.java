import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-06
 * Time: 16:17
 */

/*
 * 类的作用：这是一个基于链表实现的栈
 * 类的属性：因为是基于链表实现的栈，所以有三个属性 1.栈的容量 2.栈中有效元素的个数 3.底层链表的头指针
 * 类的方法：1.push()-压栈 2.pop()-弹栈 3.peek()-弹栈，但是不删除那个元素 4.isEmpty()-判断栈空间是否为空
 * ---5.isFull()-判断栈空间是否已经满了
 * */
public class LinkedListStack<E> implements Iterable<E> {
    private int capacity;//栈的容量
    private int size;//栈的有效元素的个数
    private Node<E> head = new Node<>(null, null);//栈的底层链表的头指针，初始指向头节点

    public LinkedListStack(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> p = head.next;

            @Override
            public boolean hasNext() {
                return p != null;
            }

            @Override
            public E next() {
                E val = p.val;
                p = p.next;
                return val;
            }
        };
    }


    /*
     * 这是该栈的底层，链表类
     * */
    private static class Node<E> {
        E val;//节点的数据域
        Node<E> next;//节点的指针域

        public Node(E val) {
            this.val = val;
        }

        public Node() {
        }

        public Node(E val, Node<E> next) {
            this.val = val;
            this.next = next;
        }
    }

    /*
     * 方法作用：将指定的元素，压入栈空间中(压栈)
     * 参数：无
     * return：如果栈空间是满的，那么return false，否则，return true
     * 方法实现：首先，判断栈中有效的元素个数，是否等于栈空间的容量，如果等于直接return false
     * ---否则，就移动两个指针，创建一个新的节点，并且该节点的指针域指向原栈空间的栈顶元素，head.next
     * ---然后再将修改head.next指针域的指向
     * */
    public boolean push(E val) {
        if (isFull()) {//处理栈空间为满的情况
            return false;
        }
        head.next = new Node<>(val, head.next);
        size++;
        return true;
    }

    /*
     * 方法作用：返回栈中顶部的元素，并弹出该元素(弹栈)
     * 参数：无
     * return：栈中顶部的元素
     * 方法实现：head.next指的就是当前栈中顶部的元素，先将其进行保存，然后让head.next指针，指向该顶部元素的next指针
     * ---以达到删除该节点的方法
     * */
    public E pop() {
        if (isEmpty()) {//处理栈空间为空的情况
            return null;
        }
        Node<E> first = head.next;//栈顶的元素
        head.next = first.next;//弹出该元素
        return first.val;
    }

    /*
     * 方法作用：返回栈中顶部的元素，但是不弹出该元素
     * 参数：无
     * return：栈中顶部的元素
     * 方法实现：直接return head指针指向的节点的下一个节点的值
     * */
    public E peek() {
        if (isEmpty()) {//处理栈空间为空的情况
            return null;
        }
        return head.next.val;
    }

    /*
     * 方法作用：判断栈空间是否是空的
     * 参数：无
     * return：如果栈空间是空的，那么return true，否则，return false
     * 方法的实现：判断栈中的有效元素个数size是否是0
     * */
    public boolean isEmpty() {
        return size == 0;
    }

    /*
     * 方法作用：判断栈空间是否已经满了
     * 参数：无
     * return：如果栈空间满了，return true，否则，return false
     * 方法实现：如果栈里面有效元素的个数size==栈的容量capacity那么说明栈空间已经满了
     * ---否则，栈空间没满
     * */
    public boolean isFull() {
        return size == capacity;
    }
}
