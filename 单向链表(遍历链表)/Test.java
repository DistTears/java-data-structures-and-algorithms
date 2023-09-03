import java.util.Iterator;
import java.util.function.Consumer;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 17:51
 */
/*
 * 这里写的是三种遍历链表的方法
 * 1.while或者for循环(使用Consumer接口) 2.迭代器遍历 3.递归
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
        //head = new Node(vaule, null);
        //2.当链表不为空的时候,
        /*
         *步骤:新添加的节点的下一个指针的指向是下一个节点,头指针的指向是新的节点
         *  细节:因为现在的头指针指向的节点还是没添加新的节点前的第一个节点,所以头指针指向的节点就可以表示新节点的下一个节点指针
         * 的位置
         * */
        head = new Node(vaule, head);//因为当链表为空的时候,head指针初始为null,所以也可以直接用该式子表示
    }

    //=======================================================================================================
    /*
     * 第一种遍历方式:使用while()或者for循环进行遍历(Consumer接口)
     * */
    public void loop1(Consumer<Integer> consumer) {
        Node p = head;//一个指向第一个节点的指针
        //当p指向的数据为null的时候,表示链表已经被遍历完
       /* while (p != null) {
            consumer.accept(p.vaule);//处理p指针指向节点的值
            p = p.next;//让p指针指向下一个节点
        }*/
        //for循环
        for (Node p1 = head; p != null; p = p.next) {
            consumer.accept(p.vaule);////处理p指针指向节点的值
        }
    }

    /*
     * 第二种遍历方式:使用迭代器的方式遍历链表
     * */
    @Override
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {
            Node p = head;

            @Override
            public boolean hasNext() {//查看下一个元素是否存在
                return p != null;
            }

            @Override
            public Integer next() {//返回此时指针指向的元素,并将指针指向下一元素
                int vaule = p.vaule;
                p = p.next;
                return vaule;
            }
        };
    }
}
