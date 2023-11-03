import java.util.LinkedList;
import java.util.PriorityQueue;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-03
 * Time: 23:05
 */
/*
* 题目：合并K个升序链表 - 来自于leetcode23
* ==================================================
* 解释：[
  1->4->5,
  1->3->4,
  2->6
]
将它们合并到一个有序链表中得到。
1->1->2->3->4->4->5->6
* ===================================================
* 解题思路：
* 1.首先，使用基于小顶堆实现的优先级队列，将每个链表的头节点，存储该队列中
* 2.其次，创建一个新的链表，并设置头节点和头指针
* 3.然后，循环的将队列中的头节点依次出队(因为小顶堆实现的优先级队列，队头元素一定是队列中最小的那个元素)，放入新的链表中，并将出队的结点的下一个结点添加进队列中
* 4.最后，循环终止的条件就是，队列为空，返回新链表的首元结点即可
* */
public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> priorityQueue = new PriorityQueue<>(lists.length, (o1, o2) -> o1.val - o2.val);//小顶堆实现的优先级队列
        for (ListNode i : lists) {
            if (i != null) {//只有不是null的链表才可以添加进队列
                priorityQueue.offer(i);//将各个链表的头节点插入到队列中
            }
        }
        ListNode link = new ListNode(-1, null);//新的链表的头节点
        ListNode head = link;//头指针
        while (!priorityQueue.isEmpty()) {
            ListNode min = priorityQueue.poll();//最小的那个结点
            head.next = min;
            head = min;//更新指针
            if (min.next != null) {
                priorityQueue.offer(min.next);
            }
        }
        return link.next;
    }
}
