import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-04
 * Time: 13:30
 */
/*
 * 该方法主要用于删除第一个节点
 * ========================================
 * 删除第一个节点的方法就是让该节点与链表断开练习,让其头直接指向第二个节点即可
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

    //===============================================================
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
}
