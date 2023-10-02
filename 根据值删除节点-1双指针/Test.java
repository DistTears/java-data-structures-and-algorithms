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
     * 方法实现：使用双指针left和right,left开始指向首元结点，right开始指向次节点，然后判断此时right的值是不是要
     * ---删除的值，如果是那么就让left的指针域指向right的指针域从而删除right位置的节点，并向后移动right指针
     * ---如果不是，那么就让left和right指针都向后移动一位，循环终止的条件就是right指针指向null
     * 细节：对于如果要删除第一个元素，那么给一个头节点会更好处理，要删除首元节点的问题
     * */
    public ListNode removeElements(ListNode head, int val) {
        ListNode p = new ListNode(-1, head);//头节点，为了处理需要删除首元节点的情况
        ListNode left = p;//左指针指向头节点
        ListNode right = head;//让右指针指向首元节点
        while (right != null) {//循环终止的条件就是right为null，指向链表的尾部
            if (right.vaule == val) {
                //如果等于要删除的值1.left指针域指向right指针域2.right指针域向后移动
                left.next = right.next;
                right = right.next;
            } else {
                //如果不等于要删除的值1.left指针向后移动2.right指针向后移动
                left = left.next;
                right = right.next;
            }
        }
        //细节：这个地方不能直接返回head，因为head并没有做删除处理，如果要删除的是首元节点，就会出现
        //---删除失败的情况
        return p.next;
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
