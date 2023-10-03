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
     * 方法作用：合并两个有序的链表
     * 参数1：链表1的首元节点
     * 参数2：链表2的首元节点
     * return：当两个链表中的任意一个比较完毕的时候，就直接return 另一个没完毕链表
     * ---当一个链表的首元节点比另一个链表的首元节点小的时候，就可以return 当前的节点
     * ---同时，也应该去合并一下当前节点的后续的子链表
     * 方法实现：使用递归方法进行处理,
     * */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //当两个链表中的任意一个比较完毕的时候，就直接return 另一个没完毕链表
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.vaule < list2.vaule) {
            //当一个链表的首元节点比另一个链表的首元节点小的时候，就可以return 当前的节点
            //同时，也应该去合并一下当前节点的后续的子链表
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }


    public static void main(String[] args) {
        ListNode o5 = new ListNode(4, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(4, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode w5 = new ListNode(4, null);
        ListNode w4 = new ListNode(3, w5);
        ListNode w3 = new ListNode(3, w4);
        ListNode w2 = new ListNode(2, w3);
        ListNode w1 = new ListNode(1, w2);
        System.out.println(w1);
        ListNode n1 = new Test().mergeTwoLists(o1, w1);
        System.out.println(n1);
    }
}
