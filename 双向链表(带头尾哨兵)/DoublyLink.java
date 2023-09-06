import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-06
 * Time: 22:42
 */
/*
 * 双向链表的类:带头尾哨兵
 * 双向链表的方法:
 * 1.查找节点的方法
 * 2.插入节点的方法
 * 3.添加头节点的方法
 * 4.删除节点的方法
 * 5.删除尾节点的方法(双向链表独特的方法)
 * 6.添加尾节点的方法(双向链表独特的方法)
 * 7.迭代器遍历的方法
 * 8.抛出异常的方法
 * */
public class DoublyLink implements Iterable<Integer> {
    private Node head;//头哨兵
    private Node tail;//尾哨兵

    /*
     * 链表的构造方法:用于初始化头哨兵和尾哨兵
     * */
    public DoublyLink() {
        /*
         * 双向链表具有两个哨兵,一个头哨兵一个尾哨兵
         * 并且在双向链表为空的情况下,头指针的下一个指针指向尾指针
         * ---尾指针的上一个指针指向头指针
         * */
        head = new Node(null, 666, null);//头哨兵
        tail = new Node(null, 666, null);//尾哨兵
        head.next = tail;//头指针的下一个指针指向尾指针
        tail.prev = head;//尾指针的上一个指针指向头指针
    }


    /*
     * 节点内部类:用于创建节点
     * 双向链表的节点中有三个属性:1.指向上一个节点的指针 2.节点的值 3.指向下一个节点的指针
     * */
    private class Node {
        Node prev;//指向上一个节点的指针
        int value;//节点的值
        Node next;//指向下一个节点的指针

        //构造方法,用于创建节点
        public Node(Node prev, int value, Node next) {
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }

    /*
     * 根据索引查询节点的方法
     * 参数1:要查询节点的索引
     * return:要查询的节点
     * 方法的实现:从头哨兵开始遍历所有的节点,直到尾哨兵结束,头哨兵的索引为-1,后面的节点依次递增
     * */
    private Node findNode(int index) {
        int i = -1;
        for (Node p = head; p != tail; p = p.next, i++) {
            if (index == i) {
                //存在该索引就去返回该索引的节点
                return p;
            }
        }
        //没找到该索引的节点,索引出现错误
        return null;
    }

    /*
     * 向链表中根据索引插入节点
     * 参数1:要插入链表中的位置 - 索引
     * 参数2:要插入节点的值
     * return:插入成功返回ture,插入失败返回false
     * 方法的实现:找到要插入索引位置的上一个节点,并通过该上一个节点找到要插入位置的原来的节点,
     * ---让上一个节点的下一个指针指向新的节点,原来的节点的上一个节点指向新节点
     * ---让新节点的上一个指针指向上一个节点,下一个指针指向原来的节点
     * */
    public boolean insert(int index, int value) {
        Node prev = findNode(index - 1);//要插入位置的上一个节点
        if (prev == null) {
            throw illegal(index);
        }
        Node next = prev.next;//要插入位置的原来的节点
        Node newNode = new Node(prev, value, next);//让新节点的上一个指针指向上一个节点,下一个指针指向原来的节点
        prev.next = newNode;//让上一个节点的下一个指针指向新的节点
        next.prev = newNode;//原来的节点的上一个节点指向新节点
        return true;//添加成功
    }

    /*
     * 添加头节点的方法
     * 参数1:插入头节点的值
     * return:添加成功则返回true,因为是添加头节点,所以返回值一定是true
     * 方法实现:理由插入方法,索引设置为0
     * */
    public boolean addFirst(int value) {
        insert(0, value);
        return true;
    }

    /*
     * 删除节点的方法
     * 参数1:要删除节点的索引
     * return:被删除索引的值
     * 方法实现:根据索引寻找要被删除的节点,然后找到被删除节点的上一个节点和下一个节点
     * ---让上一个节点的下一个指针指向下一个节点,让下一个节点的上一个指针,指向上一个节点
     * */
    public int remove(int index) {
        Node removed = findNode(index);//要被删除的节点
        if (removed == null) {
            throw illegal(index);
        }
        Node prev = removed.prev;//被删除节点的上一个节点
        Node next = removed.next;//被删除节点的下一个节点
        prev.next = next;//让上一个节点的下一个指针指向下一个节点
        next.prev = prev;//让下一个节点的上一个指针,指向上一个节点
        return removed.value;//返回被删除节点的值
    }

    /*
     * 删除尾节点的方法
     * 无参数
     * return:被删除尾节点的值
     * 方法实现:使用尾哨兵找到尾节点,再找到尾节点的上一个节点
     * ---让上一个节点的下一个指针指向尾哨兵,尾哨兵的上一个指针指向上一个节点
     * */
    public int removeLast() {
        Node end = tail.prev;//要删除的尾节点
        if (end == head) {//如果尾节点就是头哨兵,那么链表为空
            throw illegal(0);
        }
        Node prev = end.prev;//尾节点的上一个节点
        prev.next = tail;//让上一个节点的下一个指针指向尾哨兵
        tail.prev = prev;//尾哨兵的上一个指针指向上一个节点
        return end.value;
    }

    /*
     * 添加尾节点的方法
     * 参数：要添加的节点值
     * return:添加成功返回true,因为是添加尾节点所以一定会true
     * 方法实现:使用尾哨兵找到链表的尾节点,让尾节点的下一个指针指向新的节点
     * ---尾哨兵的上一个指针指向新的节点
     * ---新的节点的上一个指针指向原尾节点,下一个指针指向尾哨兵
     * */
    public boolean addLast(int value) {
        Node end = tail.prev;//尾节点
        Node lastNode = new Node(end, value, tail);//新的节点的上一个指针指向原尾节点,下一个指针指向尾哨兵
        end.next = lastNode;//让尾节点的下一个指针指向新的节点
        tail.prev = lastNode;//尾哨兵的上一个指针指向新的节点
        return true;
    }

    /*
     * 遍历链表的方法
     * 方法的实现:让链表类继承Iterable迭代器接口,重写hasNext方法和next方法
     * */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            Node p = head.next;

            @Override
            public boolean hasNext() {
                return p != tail;
            }

            @Override
            public Integer next() {
                int value = p.value;
                p = p.next;
                return value;
            }
        };
    }

    /*
     * 索引不合法的异常方法
     * */
    public IllegalArgumentException illegal(int index) {
        return new IllegalArgumentException(String.format("index[%d]不合法", index));
    }
}
