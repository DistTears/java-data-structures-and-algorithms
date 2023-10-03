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
     * 方法实现：定义两个双指针p1,p2,p1初始化为首元节点，p2初始化为次节点，然后循环判断p1.val==p2.val是否相等
     * ---如果相等，那么通过改变p1指向节点的指针域对p2指向的节点进行删除，并将p2指针向后移动
     * ---如果不相等，那么将p1指针和p2指针都想后移动
     * ---循环终止的条件就是,p2指针指向了链表的尾部null
     * */
    public ListNode deleteDuplicates(ListNode head) {
        //先处理当链表为空或者链表只有一个元素的情况，不需要去重
        if (head == null || head.next == null) {
            return head;
        }
        ListNode p1 = head;//定义慢指针
        ListNode p2;//定义快指针
        while ((p2 = p1.next) != null) {//循环终止的条件就是,p2指针指向了链表的尾部null
            if (p1.vaule == p2.vaule) {
                p1.next = p2.next;//如果相等，那么通过改变p1指向节点的指针域对p2指向的节点进行删除，并将p2指针向后移动
            } else {
                p1 = p1.next;//如果不相等，那么将p1指针和p2指针都想后移动
            }
        }
        return head;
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
