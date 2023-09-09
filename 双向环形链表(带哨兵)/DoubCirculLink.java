import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-09
 * Time: 17:25
 */
/*
 * 双向环形链表:是一个首尾相连的链表,可以很快速的对链表中的元素进行操作
 * =================================================================
 * 双向环形链表的操作方法:
 * 1.遍历链表
 * 2.添加首元节点
 * 3.添加尾节点
 * 4.查找节点
 * 5.插入节点
 * 6.删除首元节点
 * 7.删除尾节点
 * 8.删除节点
 * */
public class DoubCirculLink implements Iterable<Integer> {
    private Node head = new Node(null, 123, null);//哨兵节点/头节点

    /*
     * 链表的构造方法,用于初始化哨兵节点
     * 作用:让哨兵节点的两个指针都指向自己,因为双向环形链表的起点和终点都必须是哨兵节点
     * */
    public DoubCirculLink() {
        head.prev = head;
        head.next = head;
    }


    /*
     * 节点内部类
     * */
    private class Node {
        Node prev;//节点的上一个指针
        int value;//节点的数据域
        Node next;//节点的下一个指针

        /*
         * 构造方法：用于创建节点对象
         * */
        public Node(Node prev, int value, Node next) {
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }

    /*
     * 添加首元节点的方法
     * 参数：首元节点的数据域
     * return:是否添加成功
     * 方法实现：调控四个指针，让哨兵节点的下一个指针指向新节点
     * ---让新节点的上一个指针指向哨兵节点，下一个指针指向原哨兵节点的下一个指针
     * ---让原哨兵节点的下一个指针的节点的上一个指针指向新的节点
     * */
    public boolean addFirst(int value) {
        Node p = head.next;//找到哨兵指针下一个指针指向的节点
        Node newNode = new Node(head, value, p);//创建新的首元节点,上一个指针指向哨兵,下一个哨兵指向哨兵下一个指针指向的原节点
        head.next = newNode;//让哨兵下一个指针指向新的首元节点
        p.prev = newNode;//让哨兵指针的下一个指针指向的原节点的上一个节点指向新节点
        return true;
    }

    /*
     * 添加尾节点的方法
     * 参数:首元节点的数据域
     * return:是否添加成功
     * 方法实现：调控四个指针,让哨兵节点的上一个指针指向新的节点
     * ---让新的节点的上一个指针哨兵节点的上一个指针的原节点，新的节点的下一个指针指向哨兵节点
     * ---让上一个指针哨兵节点的上一个指针的原节点的下一个指针指向新的节点
     * */
    public boolean addLast(int value) {
        Node p = head.prev;//原链表的尾节点
        Node newNode = new Node(p, value, head);//让新的节点的上一个指针哨兵节点的上一个指针的原节点，新的节点的下一个指针指向哨兵节点
        head.prev = p;
        p.next = newNode;
        return true;
    }

    /*
     * 查找节点
     * 参数:要查找节点的值
     * return:要查找的节点
     * 方法实现:遍历链表,直到再一次遇到哨兵节点终止
     * */
    public Node find(int value) {
        Node p = head.next;
        while (p != head) {
            if (p.value == value) {
                return p;
            }
            p = p.next;
        }
        return null;
    }

    /*
     * 根据索引找到节点的方法
     * */
    public Node seek(int index) {
        int i = 1;
        for (Node p = head.next; p != head; i++, p = p.next) {
            if (index == i) {
                return p;
            }
        }
        return null;
    }

    /*
     * 插入节点的方法
     * 参数1：要插入节点的位置
     * 参数2：要插入节点的值
     * return:插入是否成功
     * 方法实现：找到要插入位置的节点和此位置的上一个节点，调节四个指针的指向
     * */
    public boolean insert(int index, int value) {
        Node prev = seek(index - 1);//找到该位置的上一个节点
        if (prev == null) {
            throw new IllegalArgumentException(String.format("不合法"));
        }
        Node local = seek(index);//找到该位置的节点
        Node newNode = new Node(prev, value, local);//调节新的节点的指针走向
        prev.next = newNode;
        local.prev = newNode;
        return true;
    }

    /*
     * 删除节点的方法
     * */
    public int remove(int value) {
        Node p = find(value);//要查找的节点
        if (p == null) {
            throw new IllegalArgumentException(String.format("不合法"));
        }
        Node prev = p.prev;//查找节点的上一个节点
        Node next = p.next;//查找节点的下一个节点
        prev.next = next;
        next.prev = prev;
        return p.value;
    }

    /*
     * 遍历链表的方法
     * 方法的实现:重写hasNext方法和next方法,
     * */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            Node p = head.next;//指向首元节点的指针

            @Override
            public boolean hasNext() {//停止遍历的条件 - 当再一次遍历到哨兵指针的时候停止遍历
                return p != head;
            }

            @Override
            public Integer next() {
                int value = p.value;//当前节点的值
                p = p.next;//让其指向下一个节点
                return value;
            }
        };
    }
}
