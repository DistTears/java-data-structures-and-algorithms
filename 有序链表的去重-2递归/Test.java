import java.awt.*;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-01
 * Time: 22:56
 */
public class Test {
    /*
     * 作用：去除链表中值重复的节点
     * 参数：要去重的链表的首元节点
     * return：去重后的链表的首元节点
     * 方法实现：调用递归方法
     * */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode n1 = fun(head);
        return n1;
    }

    /*
     * 作用：去除链表中值重复的节点
     * 参数：要去重的链表的首元节点
     * return：如果链表为空或者只有一个节点，那么直接return 链表的首元节点
     * ---其次，如果本节点和下一个节点的值相等，那么就返回下一个节点，过滤掉该节点
     * ---如果不相等，那么就返回该节点，因为该节点后续的链表还没去重，所以要给后面的也去去重
     * 方法实现：
     * */
    public ListNode fun(ListNode head) {
        if (head == null || head.next == null) {
            return head;//如果链表为空或者只有一个节点，那么直接return 链表的首元节点
        }
        if (head.vaule == head.next.vaule) {
            //如果本节点的值和下一个节点的值相等，那么return下一个节点，不保留本节点
            return fun(head.next);
        } else {
            //如果本节点的值和下一个节点的值不相等，那么return本节点，并保留后面去重后的节点
            head.next = fun(head.next);

            return head;
        }

    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(4, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().deleteDuplicates(o1);
        System.out.println(n1);
    }
}
