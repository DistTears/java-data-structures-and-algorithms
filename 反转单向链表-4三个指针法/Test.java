/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-01
 * Time: 22:56
 */
public class Test {
    /*
     * 作用：反转单向链表
     * 参数1：原链表的头部
     * 方法实现：三个指针o1,o2,n1,o1表示原链表的头部，o2表示原链表的第二个结点，n1表示新链表的头部
     * */
    public ListNode reverse(ListNode o1) {
        //处理边界情况，1。当链表为空或者只有一个节点
        if (o1 == null || o1.next == null) {
            return o1;
        }
        ListNode o2 = o1.next;//o2指向链表的第二个结点
        ListNode n1 = o1;//新链表的开始头部就是原链表的头部
        while (o2!= null) {//循环的终止条件就是到达链表的尾节点
            //第一步，让原链表的头部指向其下下个节点
            o1.next = o2.next;
            //第二步，让此时的o2指针指向的节点，指向新链表的头部
            o2.next = n1;
            //第三步，更新原链表的头部和第二个节点
            n1 = o2;
            //第四步，更新第二个节点
            o2 = o1.next;
        }
        return n1;
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(5, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(3, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().reverse(o1);
        System.out.println(n1);
    }
}
