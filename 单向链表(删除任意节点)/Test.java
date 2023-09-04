import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-04
 * Time: 13:30
 */
/*
 * 该方法主要用于删除给定的索引处的节点
 * ========================================
 * 删除任意节点的方法就是先找到要删除节点索引的上一个节点,然后让该节点的指针指向,要删除节点的下一个节点即可
 * */
public class Test implements Iterable<Integer> {
    private Node head;//头节点


    /*
     * 这是一个内部类,在其内部包含着,单向链表中一个节点的值和指向下一个节点的指针
     * 细节:在这里Node类为什么要用static修饰符修饰?
     * ---因为该类的内部没有使用到任何和外部类对象相关的属性和方法,所以可以进行修饰
     * */
    private static class Node {
        int vaule;//一个节点所包含的值
        Node next;//一个节点所指向下一个节点的指针

        public Node(int vaule, Node next) {
            this.vaule = vaule;
            this.next = next;
        }
    }

    /*
     * 作用:给链表添加第一个节点
     * 参数1:该参数是指要添加节点的值
     * */
    public void addFist(int vaule) {
        //1.当链表为空的时候,让头指针的指针直接指向该要添加的节点
        // head = new Node(vaule, null);
        //2.当链表不为空的时候,
        /*
         *步骤:新添加的节点的下一个指针的指向是下一个节点,头指针的指向是新的节点
         *  细节:因为现在的头指针指向的节点还是没添加新的节点前的第一个节点,所以头指针指向的节点就可以表示新节点的下一个节点指针
         * 的位置
         * */
        head = new Node(vaule, head);//因为当链表为空的时候,head指针初始为null,所以也可以直接用该式子表示
    }

    @Override
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {
            Node p = head;

            @Override
            public boolean hasNext() {
                return p != null;
            }

            @Override
            public Integer next() {
                int value = p.vaule;
                p = p.next;
                return value;
            }
        };
    }

    /*
     * 方法的作用:通过索引遍历链表返回索引对应的节点
     * 参数:想要搜寻节点的索引值
     * */
    private Node findNode(int index) {
        //通过遍历链表的节点,得到链表的索引
        int i = 0;
        for (Node p = head; p != null; p = p.next, i++) {
            if (i == index) {
                //如果索引符合范围,那么就返回该索引的节点
                return p;
            }
        }
        //如果索引不符合范围,那么就返回null
        return null;
    }

    /*
     * 方法的作用,删除第一个节点
     * 无参数
     * 返回值:返回被删除的那个节点的值
     */
    public int removeFirst() {
        //首先判断链表为空的情况
        if (head == null) {
            //链表为空则抛出异常
            throw new IllegalArgumentException(
                    String.format("链表为空！")
            );
        }
        //记录被删除节点的值
        int value = head.vaule;
        //如果链表不为空,那么让头部指针指向第二个节点
        /*
         * 细节:在原链表中,head指针指向第一个节点,第一个节点的指针指向第二个节点
         * ---所以,head.next就表示第二个节点,删除第一个节点,相当于直接把第头节点指向
         * ---第二个节点也就是 - head  =  head.next;
         * */
        head = head.next;
        //返回被删除节点的值
        return value;
    }

    //==================================================================================
    /*
     * 方法的作用:删除给定索引的节点
     * 参数:要删除节点的索引
     * return:被删除的节点的值
     * */
    public int remove(int index) {
        //1.判断第一种情况,索引为0的话,就直接调用删除头节点方法
        if (index == 0) {
            removeFirst();
            return head.vaule;
        }
        //找到要删除节点的上一个节点
        Node node = findNode(index - 1);
        //2.判断第二种情况,如果没有找到上一个索引,说明给定的索引有问题抛出异常
        if (node == null) {
            throw new IllegalArgumentException(
                    String.format("index[%d]不合法", index));
        }
        //获取到要被删除的节点
        Node node1 = node.next;
        //3.判断第三种情况,要被删除的节点不存在,则抛出异常
        if (node1 == null) {
            throw new IllegalArgumentException(
                    String.format("index[%d]不合法", index));
        }
        //最后以上的三种情况都不符合,说明该元素存在并且不位于头部,则可以进行删除
        node.next = node1.next;

        //最后返回要删除节点的值
        return node1.vaule;

    }
}
