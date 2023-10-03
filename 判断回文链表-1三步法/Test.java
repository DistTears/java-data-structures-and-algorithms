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
     * 方法的作用：判断给定的链表是不是回文链表
     * 参数：要判断的链表
     * return：如果是回文链表那么return true 否则 return false
     * 方法实现：三步法：1.先寻找中心节点的子链表 2.将中心节点子链表进行反转 3.将反转后的子链表一个一个和给定的链表
     * ---进行比较，直到子链表被比较完，
     * */
    public boolean isPalindrome(ListNode head) {
        //1.先寻找链表的中心节点
        ListNode middle = middleNode(head);//中心节点
        //2.将中心节点的子链表进行反转
        ListNode reverseSon = reverseLink(middle);
        //3.将得到的子链表和给定的链表进行比较
        while (reverseSon != null) {
            if (reverseSon.vaule != head.vaule) {
                return false;
            }
            reverseSon = reverseSon.next;
            head = head.next;
        }
        return true;
    }

    //反转链表
    private ListNode reverseLink(ListNode head) {
        if (head == null || head.next == null) {//处理一下链表为空或者只有一个节点的情况
            return head;
        }
        ListNode n1 = null;
        while (head != null) {
            ListNode n2 = head.next;
            head.next = n1;
            n1 = head;
            head = n2;
        }
        return n1;
    }

    //找到链表的中心节点
    public ListNode middleNode(ListNode head) {
        if (head == null || head.next == null) {//处理一下链表为空或者只有一个节点的情况
            return head;
        }
        ListNode left = head;//慢指针
        ListNode right = head;//快指针
        while (right != null && right.next != null) {//循环终止的条件就是right指针走向了链表的尾部
            left = left.next;//慢指针走一步
            right = right.next.next;//快指针走两步
        }
        return left;//最后left指针的只想就是链表的中间节点
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(1, null);
        ListNode o4 = new ListNode(2, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        System.out.println(new Test().isPalindrome(o1));
    }
}
