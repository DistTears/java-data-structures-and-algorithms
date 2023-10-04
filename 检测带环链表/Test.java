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
     * 方法实现：双指针法：定义两个指针，初始都指向链表的首元节点，慢指针一次走一个节点，快指针一次走两个节点，
     * ---如果发现快指针的值为null或者快指针的下一个节点为null，那么说明该链表不带有环形链表
     * ---如果发现快指针和慢指针相遇了，那么说明该链表带有环形链表
     * */
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {//处理一下链表为空，或者只有一个节点的情况
            return false;
        }
        ListNode left = head;//慢指针
        ListNode right = head;//快指针
        while (right != null && right.next != null) {//循环终止的条件就是快指针走到了链表的尾部，说明不带有环形链表
            left = left.next;//慢指针走一步
            right = right.next.next;//快指针一次走两步
            if (left == right) {//如果两个指针相遇，说明带有环形链表
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(1, null);
        ListNode o4 = new ListNode(2, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        System.out.println(new Test().hasCycle(o1));
    }
}
