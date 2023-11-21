/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 18:25
 */
/*
 * 在一个链表中给最后的节点后再添加一个新的节点
 * */
public class Test {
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
        head = new Node(vaule, null);
        //2.当链表不为空的时候,
        /*
         *步骤:新添加的节点的下一个指针的指向是下一个节点,头指针的指向是新的节点
         *  细节:因为现在的头指针指向的节点还是没添加新的节点前的第一个节点,所以头指针指向的节点就可以表示新节点的下一个节点指针
         * 的位置
         * */
        head = new Node(vaule, head);//因为当链表为空的时候,head指针初始为null,所以也可以直接用该式子表示
    }

    //=============================================================================================
    /*
     * 方法的作用:在链表的末尾添加一个新的节点
     * 参数:添加新的节点的值
     * */
    public void addList(int vaule) {
        Node p = findList();//找到链表中的最后节点的指针
        //如果链表为空,那么添加元素就和添加首元素一样
        if (p == null) {
            addFist(vaule);
            return;
        }
        //如果链表不为空,那么就给最后的节点后添加新的节点位置
        p.next = new Node(vaule, null);
    }

    /*
     * 方法的作用:找到链表中最后一个节点的指针
     * */
    private Node findList() {
        //如果链表为空,那么直接返回null
        if (head == null) {
            return null;
        }
        //如果链表不为空,则遍历链表,去找最后一个节点的指针
        Node p = head;
        //遍历链表直到最后一个节点
        while (p.next != null) {
            p = p.next;
        }
        return p;
    }
}
