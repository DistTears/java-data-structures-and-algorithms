import java.util.Arrays;
import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 9:53
 */
/*
* leetcode239
给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。

返回 滑动窗口中的最大值 。



示例 1：

输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
输出：[3,3,5,5,6,7]
解释：
滑动窗口的位置                最大值
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7
示例 2：

输入：nums = [1], k = 1
输出：[1]
* ==================================================================================================
* 核心思想： - 单调递减队列
* 解题步骤：
* ---1.首先，创建一个单调递减队列数据结构，
* ---2.然后，循环遍历给定的nums数组，并且将元素添加入单调队列中，
* ---3.接着，判断是否有数据超出滑动窗口的范围外(当i>k的时候判断i-k索引位置的元素是否等于队头元素，如果相等则弹出)
* ---(在这里为什么不能用队列大小来判断是否存在范围外的数据？因为有可能队列大小不够的时候也存在范围外的数据)
* ---4.最后，当i的值>=k-1的时候，队列满足条件，此时将队头元素添加入集合中，最后将集合使用流转换为数组返回即可
* ===============================================================================================
* */
public class Leetcode239 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        MonotonicDecreasingQueue queue = new MonotonicDecreasingQueue();//单调队列
        LinkedList<Integer> list = new LinkedList<>();//集合
        for (int i = 0; i < nums.length; i++) {
            if (i >= k && queue.peek() == nums[i - k]) {
                //如果队列中有数据在滑动窗口范围外，则删除
                queue.poll();
            }
            queue.offer(nums[i]);
            //走到这说明队头元素就是此滑动窗口范围中的最大值
            if (i >= k - 1) {
                list.add(queue.peek());//将队头元素添加到集合中
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Leetcode239().maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
    }
}
