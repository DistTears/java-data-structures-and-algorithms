/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-01
 * Time: 22:56
 */
class Link {//链表类
    ListNode head;//首元节点

    public Link(ListNode head) {
        this.head = head;
    }

    //添加头节点的方法
    public void addFirst(ListNode first) {
        first.next = head;
        head = first;
    }

    //删除头节点的方法
    public ListNode removeFirst() {
        ListNode first = head;
        if (first != null) {
            head = first.next;
        }
        return first;
    }
}

public class Test {
    /*
     * 作用：反转单向链表
     * 参数1：原链表的头部
     * 方法实现：这个方法需要一边将原链表的节点拿走，一边放在新链表的头部，所以为了更好的操作
     * 创建一个链表类，写上两个方法(添加头节点和去除头节点的方法)，最后去除头节点操作在原链表
     * 添加头节点操作在新的链表上就可以
     * */
    public ListNode reverse(ListNode head) {
        Link linkOrd = new Link(head);//原链表
        Link linkNew = new Link(null);//新链表
        while (true) {
            ListNode firstOrd = linkOrd.removeFirst();//原链表的首元节点
            if (firstOrd == null) {
                break;
            }
            linkNew.addFirst(firstOrd);//给新链表添加首元节点
        }
        return linkNew.head;//最后返回该新链表的首元节点
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(5, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(3, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        ListNode n1 = new Test().reverse(o1);
        System.out.println(n1);
    }
}
