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
     * 细节：因为尾节点的排号是从0开始的，所以如果要删除链表的首元节点是不能够成功的，需要加上头节点，从头节点开始
     * */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode first = new ListNode(-1, head);
        remove(first, n);
        return first.next;
    }

    /*
     * 作用：递归实现删除链表中倒数第n个节点
     * 参数1：链表的首元节点
     * 参数2：要删除倒数的节点
     * return：返回将链表倒序的排号
     * 方法实现：使用递归思想，先找到链表的尾节点，当然也是递归的终止条件，就是当head==null的时候
     * ---此时应该return 0(为什么？因为如果我要删除倒数第一个节点，那么此时应该退出到倒数第一个节点的上一个节点的位置)
     * ---(让这个节点的return 为1，才能通过指针域的改变，对节点进行删除)。最后，从后往前return的值依次+1即可
     * */
    public int remove(ListNode head, int n) {
        if (head == null) {//递归退出的条件，找到尾节点
            return 0;
        }
        int nth = remove(head.next, n);//开始递归，找到下一个节点的排号
        if (nth == n) {//如果该层循环节点的下一个节点就是要删除的节点，那么就将该层的指针域指向下下层，从而删除下一层的节点
            head.next = head.next.next;

        }
        return nth + 1;
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(5, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(3, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().removeNthFromEnd(o1, 5);
        System.out.println(n1);
    }
}
