/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-06
 * Time: 23:25
 */
/*
 * 数据流中的第K大元素 -来自leetcode703
 * ========================================================================
 * 解题思路： - 主实现都写在add方法中
 * ---1.首先，如果堆空间不为满，那么调用offer方法将val插入到堆空间中
 * ---2.其次，如果堆空间满了，那么将插入的元素和堆首部元素进行比较，
 * ---如果，插入的元素大于堆首部元素，那么就替换掉堆首部元素，否则不处理
 * ---3.最后，返回堆首部元素即可
 * */
public class KthLargest {
    private My_Heap heap;//堆空间

    public KthLargest(int k, int[] nums) {
        heap = new My_Heap(k);
        for (int i : nums) {
            add(i);
        }
    }

    public int add(int val) {
        if (!heap.isFull()) {
            heap.offer(val);
        } else {
            if (heap.peek() < val) {
                heap.replace(val);
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        KthLargest kthLargest = new KthLargest(3, new int[]{4, 5, 8, 2});
        System.out.println(kthLargest.add(3));   // return 4
        System.out.println(kthLargest.add(5));   // return 5
        System.out.println(kthLargest.add(10));  // return 5
        System.out.println(kthLargest.add(9));   // return 8
        System.out.println(kthLargest.add(4));   // return 8
    }
}
