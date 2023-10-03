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
     * 方法作用：合并数组中所有的有序链表，并按照顺序排列
     * 参数：一个存放多个有序链表的数组
     * return：合并后链表的首元节点(当数组为空的时候，没有合并后的新链表则return null)
     * 方法实现：调用递归方法实现
     * */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        return split(lists, 0, lists.length - 1);//调用递归方法
    }

    /*
     * 方法作用：采用分而治之的递归思想，对数组中的所有链表进行分割，并两个两个的合并，从而合并所有的链表
     * 参数1：存放链表的数组
     * 参数2：要合并的多个链表的左边界
     * 参数3：要合并的多个链表的右边界
     * return：当i==j的时候，说明此时要合并的链表只有一个，不用合并，直接return 该链表即可
     * ---然后一点一点的退出递归，每两个链表就合并，并返回合并后的新链表，
     * */
    public ListNode split(ListNode[] lists, int i, int j) {
        if (i == j) {//当i==j的时候，要处理的链表只有一个，一个链表不需要合并，此时直接return 该链表
            return lists[i];
        }
        int mid = (i + j) >>> 1;//将数组中的多个链表进行分割处理
        ListNode left = split(lists, i, mid);//处理左边的所有链表
        ListNode right = split(lists, mid + 1, j);//处理右边的所有链表
        return mergeTwoLists(left, right);//合并两个链表，并返回合并后的链表的首元节点
    }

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
        ListNode n1 = new Test().mergeKLists(new ListNode[]{o1, w1});
        System.out.println(n1);
    }
}
