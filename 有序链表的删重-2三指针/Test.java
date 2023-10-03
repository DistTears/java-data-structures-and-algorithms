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
     * 作用：删除链表中值重复的节点
     * 参数：要去重的链表的首元节点
     * return：去重后的链表的首元节点
     * 方法实现：调用三个指针,p1,p2,p3，初始状态p1指向头节点，p2指向首元节点，p3指向次节点，先循环判断p2节点和p3节点
     * ---的值是否相同，如果相同，那么就循环让p3继续往后找到那个不等于p2节点的值，并让p1节点的指针域指向p3节点
     * ---这样就完成了对重复节点的删除，另外要注意的是，循环条件都是p2,p3节点!=null,
     * ---如果p2,p3节点的值不相同，那么就把p1,p2,p3三个指针向后移动
     * */
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {//处理链表为空，或者链表只有一个节点的情况
            return head;
        }
        ListNode first = new ListNode(-1, head);//定义头节点
        ListNode p1 = first;//定义p1指针并初始指向头节点
        ListNode p2;//定义p2指针
        ListNode p3;//定义p3指针
        while ((p2 = p1.next) != null && (p3 = p2.next) != null) {//给p2,p3指针初始化
            if (p2.vaule == p3.vaule) {//如果p2指针指向的节点和p3指针指向的节点相同
                while ((p3 = p3.next) != null && (p3.vaule == p2.vaule)) {//让p3指针向后找到那个不等于p2的节点

                }
                //当走到这里时，说明p3找到了那个不等于p2节点的节点
                //让p1节点的指针域指向这个p3节点
                p1.next = p3;
            } else {
                //如果p2指针和p3指针已经不相同了，那么三个指针后移，继续寻找
                p1 = p1.next;
            }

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
        ListNode n1 = new Test().deleteDuplicates(o1);
        System.out.println(n1);
    }
}
