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
     * 作用：删除链表中值重复的节点
     * 参数：要去重的链表的首元节点
     * return：如果链表为空或者链表只有一个节点，那么没有重复的节点，直接返回原链表的首元节点
     * ---如果链表的首元节点和次节点的值相同，那么就循环找到不相同的那个节点，并以此节点为首元节点开始深入递归
     * ---如果链表的首元节点和次节点的值不相同，那么就return该节点，同时将以该节点的下一个节点为首元节点的链表进行递归处理
     * 方法实现：如上可述
     * */
    public ListNode fun(ListNode head) {
        if (head == null || head.next == null) {
            return head;//如果链表为空或者只有一个节点，那么直接return 链表的首元节点
        }
        if (head.vaule == head.next.vaule) {
            //如果链表的首元节点和次节点的值相同，那么就循环找到不相同的那个节点，
            ListNode x = head.next.next;
            while (x != null && x.vaule == head.vaule) {
                x = x.next;
            }
            //找到不相同的那个节点，并以此节点为首元节点开始深入递归
            return fun(x);

        } else {
            //如果链表的首元节点和次节点的值不相同，那么就return该节点，同时将以该节点的下一个节点为首元节点的链表进行递归处理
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
