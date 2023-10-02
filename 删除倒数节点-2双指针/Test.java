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
     * 作用：删除链表中的倒数第n个节点
     * 参数1：要删除节点的链表的头部
     * 参数2：要删除倒是第n个节点
     * return：返回删除后的链表的首元节点
     * 方法实现：双指针法：定义两个指针left(慢指针)和right(快指针)，先让right指针，走向链表中第n+1个节点的位置
     * ---再让两个指针同时向后走，直到right指向链表的尾部null，此时right和left相差n+1个节点，所以，此时left指针
     * ---所在的位置就是要删除节点的上一个节点的位置，然后就可以根据该节点的指针域的修改，删除倒数第n个节点
     * */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode first = new ListNode(-1, head);//头节点
        ListNode left = first;//慢指针
        ListNode right = first;//快指针
        for (int i = 0; i < n + 1; i++) {
            right = right.next;//先把right指针移动到n+1节点的位置
        }
        while (right != null) {//再将两个指针同时向后移动，让其到达尾部的时候中间有n+1个节点
            left = left.next;//left正好处于要删除节点的上一个节点的位置
            right = right.next;
        }
        left.next = left.next.next;//删除节点
        return first.next;
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(5, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(3, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().removeNthFromEnd(o1, 2);
        System.out.println(n1);
    }
}
