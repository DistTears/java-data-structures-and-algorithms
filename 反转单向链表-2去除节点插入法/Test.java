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
     * 方法实现：创建一个新的链表，按顺序遍历原链表，将每个节点都添加到新链表的头部，就可以达到反转
     * ---链表的目的
     * */
    public ListNode reverse(ListNode head) {
        ListNode n1 = null;//创建新链表的头部
        ListNode p = head;//创建指针指向原链表的头部
        while (p != null) {//遍历到原链表的最后一个才是null
            n1 = new ListNode(p.vaule, n1);//让原链表的节点成为新链表的头部
            p = p.next;//让指针在原链表上一个一个向下移动
        }
        return n1;//最后返回新链表的头节点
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
