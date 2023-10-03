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
     * return：合并后的链表的首元节点
     * 方法实现：定义三个指针，p1,p2,p3，p1指针指向list1链表的首元节点，p2指针指向list2链表的首元节点
     * ---，p3指针指向合成后的链表的头节点，循环，然后p1指针指向的节点和p2指针指向的节点的值进行比较，哪个小就
     * ---放入到p3指向的新链表中，并把那个链表和p3链表的指针向后移动，
     * ---注意的是循环的终止条件是当任意一个链表的指针指向为null的时候，循环终止，
     * ---最后，将未指向null的那个指针表示的链表的剩余部分直接放入新的链表
     * */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode first = new ListNode(-1, null);//新链表的头节点
        ListNode p3 = first;//新链表的头指针
        ListNode p1 = list1;//list1链表的指针
        ListNode p2 = list2;//list2链表的指针
        while ((p1 != null) && (p2 != null)) {//当有任意一个链表的指针指向链表的尾部时，结束循环
            if (p1.vaule < p2.vaule) {//如果一个链表的值比另一个小，
                p3.next = p1;//那么将小的先放入新链表中
                p1 = p1.next;//移动p1指针

            } else {
                p3.next = p2;//那么将小的先放入新链表中
                p2 = p2.next;//移动p1指针
            }
            p3 = p3.next;//移动p3指针

        }
        //拼接没走到尾部的链表的剩余部分
        if (p1 != null) {
            p3.next = p1;
        } else {
            p3.next = p2;
        }
        return first.next;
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
