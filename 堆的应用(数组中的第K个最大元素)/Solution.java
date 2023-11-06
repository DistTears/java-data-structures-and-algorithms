/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-06
 * Time: 22:26
 */
/*
 * 找到数组中的第K个最大元素 - 来自leetcode215题
 * ==========================================================
 * 解决思路：运行堆中小顶堆的思路解决该问题
 * 1.首先，先将给定数组的前K个元素，根据小顶堆的思想，插入到堆的空间中
 * 2.然后，将剩下的元素一个一个的与堆空间中堆首部元素进行比较
 * 3.如果，堆首部元素比要插入的元素大，那么就不做处理
 * ---如果，堆首部元素比要插入的元素小，那么就替换该首部元素并执行下潜
 * 4.最后，循环终止的条件就是比较到数组中最后一个元素，此时，因为小顶堆的缘故，堆首部的元素就是该数组中第K个最大元素
 * */
public class Solution {
    My_Heap heap;//堆

    public int findKthLargest(int[] nums, int k) {
        heap = new My_Heap(k);//创建k个容量的堆空间即可
        for (int i = 0; i < k; i++) {
            heap.offer(nums[i]);
        }
        for (int i = k; i < nums.length; i++) {
            if (nums[i] > heap.peek()) {
                heap.replace(nums[i]);
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        int[] arr = new int[]{3, 2, 1, 5, 6, 4};
        Solution s = new Solution();
        System.out.println(s.findKthLargest(arr, 2));
        int[] arr2 = new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println(s.findKthLargest(arr2, 9));
    }
}
