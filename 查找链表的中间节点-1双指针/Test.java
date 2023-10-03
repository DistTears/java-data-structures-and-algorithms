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
     * 方法作用：查找链表的中心节点(如果有两个，那么选中右边的那个)
     * 参数：要查找链表的首元节点
     * return：找到的那个中心节点
     * 方法实现：双指针法：定义两个指针left,right，初始都指向链表的首元节点，然后循环left慢指针一次走1次
     * ---right快指针一次走两次(因为当right指针走到头的时候，走的路程正好是left指针的一半，那么此时left指针所指向的就是
     * ---该链表的中间节点)，所以，循环停止的条件就是right指针走到头(right==null或者right.next==null)
     * */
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
        ListNode o5 = new ListNode(4, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().middleNode(o1);
        System.out.println(n1);
    }
}
