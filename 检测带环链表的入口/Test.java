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
     * 方法作用：检测链表是否带有环形链表
     * 参数：要检测的链表的首元节点
     * return：如果链表带有环形链表那么return true 否则 return false
     * 方法实现：因为题目是要求检测带环链表的入口，所以该链表是一定带环形链表的，只需要在确认该链表带有环形链表的前提下
     * ---让慢指针回到链表的起点，一次走一步，让快指针留在它们第一次相遇的地方也是一次走一步，那么它们下一次相遇的地方就是
     * ---环形链表的入口(这里要注意的是：全环形链表，快慢指针第一次相遇的地方就是环形链表的入口，所以，判断它们两个第二次
     * ---相遇的语句必须要放在移动的语句前面)
     * */
    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {//处理一下链表为空，或者只有一个节点的情况
            return null;
        }
        ListNode left = head;//慢指针
        ListNode right = head;//快指针
        while (right != null && right.next != null) {//循环终止的条件就是快指针走到了链表的尾部，说明不带有环形链表
            left = left.next;//慢指针走一步
            right = right.next.next;//快指针一次走两步
            if (left == right) {//如果两个指针相遇，说明带有环形链表
                left = head;//慢指针回到起点
                while (true) {
                    if (left == right) {//这里必须把判断语句放在第一行，因为要处理全环形链表的情况
                        return left;
                    }
                    left = left.next;
                    right = right.next;
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(1, null);
        ListNode o4 = new ListNode(2, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        o2.next = o1;
        System.out.println(new Test().detectCycle(o1).vaule);
    }
}
