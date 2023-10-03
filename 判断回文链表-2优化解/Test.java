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
     * 对判断回文链表的优化：
     * 1.回文链表那么的耗费时间主要就是因为三个循环，在这里将三个循环缩减成两个循环
     * 2.将寻找中心链表和反转链表变成在一个循环中完成
     * 3.要注意的是，当把中心链表和反转链表放在一个循环中，意味着反转的链表不再是中心节点后的子链表而是中心节点前的子链表
     * 4.当最后一步，将前面反转好的子链表和中心节点后的链表进行比较的时候，如果是奇数个节点，那么此时的p2的下一个节点是null
     * ---此时要从中心节点的下一个节点进行比较，因为反转的链表是不包含中心节点的，而比较的时候是比较中心节点的，所以，必然会出错
     * */
    public boolean isPalindrome(ListNode head) {
        //1.先寻找链表的中心节点
        ListNode middle;
        if (head == null || head.next == null) {//处理一下链表为空或者只有一个节点的情况
            middle = head;
        } else {
            ListNode left = head;//慢指针
            ListNode right = head;//快指针
            ListNode n1 = null;//新链表的首元结点
            ListNode o1 = head;//原链表的首元结点
            while (right != null && right.next != null) {//循环终止的条件就是right指针走向了链表的尾部
                left = left.next;//慢指针走一步
                right = right.next.next;//快指针走两步

                //反转子链表
                o1.next = n1;//1 2 4 2 1
                n1 = o1;
                o1 = left;
            }
            //如果是奇数位节点，比较的话将从中心节点的下一个节点开始
            if (right != null) {
                left = left.next;
            }
            //开始将子链表和中心结点后的子链表做比较
            while (n1 != null) {
                if (n1.vaule != left.vaule) {
                    return false;
                }
                n1 = n1.next;
                left = left.next;
            }
        }
        return true;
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
