import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-24
 * Time: 17:36
 */
/*
leetcode1636
给你一个整数数组 nums ，请你将数组按照每个值的频率 升序 排序。如果有多个值的频率相同，请你按照数值本身将它们 降序 排序。

请你返回排序后的数组。



示例 1：

输入：nums = [1,1,2,2,2,3]
输出：[3,1,1,2,2,2]
解释：'3' 频率为 1，'1' 频率为 2，'2' 频率为 3 。
示例 2：

输入：nums = [2,3,1,3,2]
输出：[1,3,3,2,2]
解释：'2' 和 '3' 频率都为 2 ，所以它们之间按照数值本身降序排序。
示例 3：

输入：nums = [-1,1,-6,4,5,-6,1,4,1]
输出：[5,-1,4,4,-6,-6,1,1,1]
* */
public class Leetcode1636 {
    /*
     * 解题思路： - 将每个数字出现的次数按照频率进行升序，如果频率相同那么按照数值大小降序(使用流的手法)
     * 核心思想：
     * 1.首先，创建一个大小为201的count数组，用于存放数组中元素出现的次数(因为数据范围-100~100)
     * 2.然后调用Arrays.stream()方法将要排序的数组转换为流，并调用boxed()方法将其转换为包装类
     * 3.然后调用sort()方法，将排序的思路指定给比较器，
     * 4.最后，通过调用mapToInt()方法的toArray()方法，完成数组的排序
     * ===============================================================================
     * */
    public int[] frequencySort(int[] nums) {
        int[] count = new int[201];//次数数组
        for (int num : nums) {
            count[num + 100]++;//因为存在-100，所以这里的索引要+100
        }
        return Arrays.stream(nums).boxed().sorted((a, b) -> {
            int af = count[a + 100];//获取a元素的频率
            int bf = count[b + 100];//获取b元素出现的频率
            if (af < bf) {
                return -1;
            } else if (af > bf) {
                return 1;
            } else {
                //否则按照数值大小去降序排列
                return b - a;
            }
        }).mapToInt(Integer::intValue).toArray();
    }
}
