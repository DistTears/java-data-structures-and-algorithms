/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-01
 * Time: 22:56
 */
public class Test {
    /*
     * 作用：根据值删除节点张所有等于该值的节点
     * 参数1：要删除值的链表的首元节点
     * 参数2：要删除的值
     * return:返回删除后结点的首元节点
     * 方法实现：使用递归进行删除要删除的节点，1.递归的终止条件：当链表为空，或者遍历到链表的末尾的时候，链表的头部为null
     * ---那么这个时候开始return null，2.递归开始深入，缩小链表的范围，更改链表的首元节点，如果此时首元节点的值等于要
     * ---删除的值，那么就过滤该节点，return 下一节点组成的链表3.如果此时首元节点的值不等于要删除的值
     * ---那么就先删除以此时节点为首元节点的链表后续的元素，再return 该链表的头
     * */
    public ListNode removeElements(ListNode head, int val) {
        if (head == null) {
            return null;
        }
        if (head.vaule == val) {
            return removeElements(head.next, val);
        } else {
            head.next = removeElements(head.next, val);
            return head;
        }
    }

    public static void main(String[] args) {
        ListNode o5 = new ListNode(5, null);
        ListNode o4 = new ListNode(4, o5);
        ListNode o3 = new ListNode(3, o4);
        ListNode o2 = new ListNode(2, o3);
        ListNode o1 = new ListNode(1, o2);
        System.out.println(o1);
        System.out.println(new Test().removeElements(o1, 1));
    }
}
