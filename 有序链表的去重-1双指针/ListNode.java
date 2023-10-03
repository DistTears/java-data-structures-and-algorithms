import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 17:51
 */
/*
 * 这里写的是三种遍历链表的方法
 * 1.while或者for循环(使用Consumer接口) 2.迭代器遍历 3.递归
 * */
public class ListNode {
    public int vaule;//链表节点的数据域
    public ListNode next;//链表节点的指针域

    public ListNode(int vaule, ListNode next) {
        this.vaule = vaule;
        this.next = next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[");
        ListNode p = this;
        while (p != null) {
            sb.append(p.vaule);
            if (p.next != null) {
                sb.append(",");
            }
            p = p.next;
        }
        sb.append("]");
        return sb.toString();
    }


}
