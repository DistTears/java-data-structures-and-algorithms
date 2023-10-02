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
     * 方法实现：通过递归算法，找到链表中的最后一个节点，然后让节点的指针依次指向前面的节点从而
     * ---最后返回反转后链表的头节点(也就是原链表的尾节点)，达到了链表的反转
     * */
    public ListNode reverse(ListNode head) {
        if (head == null || head.next == null) {//链表为空，或者找到了尾节点是递归的终止条件
            return head;
        }
        ListNode last = reverse(head.next);//找到链表的尾节点
        /*
        * 解释：当递归到链表中最后一个节点的时候，开始退出递归，last代表反转前链表的最后一个节点
        * ---但是此时的head是前一个结点，所以使用head.next.next就是让尾节点的指针域指向前一个节点
        * ---并让前一个结点的指向为null，这样就完成了链表的反转。
        * */
        head.next.next = head;
        head.next = null;
        return last;//最后返回该尾节点，因为尾节点是反转后链表的首元节点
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
