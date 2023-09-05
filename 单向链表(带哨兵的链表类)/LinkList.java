import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-04
 * Time: 23:41
 */
/*
 * 这里写的是带哨兵的链表类
 * 链表内部设计到的一些方法:
 * 1.添加第一个节点
 * 2.遍历链表
 * 3.添加最后一个节点
 * 4.查找节点
 * 5.查找节点的值
 * 6.删除第一个节点
 * 7.删除任意的节点
 * 8.插入任意的节点
 * =========================================
 * 什么是带哨兵的链表类？就是给初始的链表头指针指向一个哨兵节点,这样就会节省链表为空的时候的代码量
 * */
public class LinkList implements Iterable<Integer> {
    private Node head = new Node(123, null);//链表的头部,让其指向一个哨兵节点


    /*
     * 创建节点内部类
     * */
    private class Node {
        int value;//节点的值
        Node next;//节点的指向下一个节点的指针

        /*
         * 构造方法,用于创建节点
         * */
        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    /*
     * 删除头部的节点
     * */
    public int removeFirst() {
        return remove(0);
    }

    /*
     * 删除任意的节点
     * 参数:要删除节点的索引
     * return:被删除的节点的值
     * */
    public int remove(int index) {
        //找到要删除节点的上一个节点
        Node last = seek(index - 1);
        if (last == null) {
            throw new IllegalArgumentException(
                    String.format("index[%d]不合法", index)
            );
        }
        //获取要被删除的节点
        Node removed = last.next;
        if (removed == null) {
            throw new IllegalArgumentException(
                    String.format("index[%d]不合法", index)
            );
        }
        //将上一个节点的指针指向被删除节点的下一个节点
        last.next = removed.next;
        //最后返回被删除的节点的值
        return removed.value;
    }

    /*
     * 查找节点的值
     * 参数:要查找的值的节点的索引
     * return:返回要查节点的值
     * */
    public int get(int index) {
        Node seek = seek(index);
        if (seek == null) {
            throw new IllegalArgumentException(
                    String.format("index[%d]不合法", index)
            );
        }
        return seek.value;
    }

    /*
     * 添加最后一个节点
     * 参数1:要添加到尾节点的值
     * return:一定会插入成功,所以返回true
     * */
    public boolean addLast(int value) {
        Node p = head;//让该指针指向哨兵节点
        int i = 0;
        for (i = -1; p != null; p = p.next, i++) {

        }
        return insert(i, value);
    }

    /*
     * 添加首节点
     * 参数1:要添加到首节点的值
     * return:一定会插入成功,所以返回true
     * */
    public boolean addFirst(int value) {
        return insert(0, value);
    }

    /*
     * 插入节点的方法insert
     *参数1：要插入的链表的位置索引
     * 参数2：要插入的节点的值
     * return:是否插入成功,成功则是true否则false
     * */
    public boolean insert(int index, int value) {
        //先找到要插入位置的上一个节点
        Node last = seek(index - 1);
        if (last == null) {
            //如果上一个元素不存在,则插入失败
            return false;
        }
        //让上一个节点的指针指向新插入的节点,新插入的节点的指针指向下一个节点
        last.next = new Node(value, last.next);
        //插入成功,true
        return true;
    }

    /*
     * 查找节点的方法seek
     * 参数1:要查找节点的索引
     * 方法的实现:去遍历链表,第一个节点的索引从0开始,后面依次递增
     * return:节点的对象
     * */
    public Node seek(int index) {
        Node p = head;//让该指针指向哨兵节点的下一个节点
        for (int i = -1; p != null; p = p.next, i++) {
            if (i == index) {
                return p;
            }
        }
        //否则没找到
        return null;
    }

    /*
     * 遍历节点的方法 - 让类去实现迭代器接口
     * 方法的实现：匿名内部类去重新hasNext方法和next方法
     * */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            Node p = head.next;//让其指向哨兵的下一个节点,哨兵不需要被遍历

            @Override
            public boolean hasNext() {//寻找下一个元素是否存在,存在则返回true,反之false
                return p != null;
            }

            @Override
            public Integer next() {//返回当前的元素,并让指针指向下一个元素
                int value = p.value;
                p = p.next;
                return value;
            }
        };
    }
}
