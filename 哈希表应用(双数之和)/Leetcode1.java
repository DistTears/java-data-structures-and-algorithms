import java.util.HashMap;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 18:08
 */
/*
leetcode1
给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。

你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。

你可以按任意顺序返回答案。



示例 1：

输入：nums = [2,7,11,15], target = 9
输出：[0,1]
解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
示例 2：

输入：nums = [3,2,4], target = 6
输出：[1,2]
示例 3：

输入：nums = [3,3], target = 6
输出：[0,1]
* */
public class Leetcode1 {
    /*
     * 哈希表解题思路：
     * ---首先，创建一个信息哈希表(HashMap)key存数据元素，value存数据元素在数组中对应的索引
     * ---循环遍历给定的数组，并保存当前元素a，和b = target-x的值，然后调用map集合里的containsKey()方法查看
     * ---b是否存在，
     * ---1.如果，存在，那么就直接返回此时的索引i和哈希表中b数据的值(索引)
     * ---2.如果没找到，那么就将当前元素作为key，其索引作为value存入哈希表中
     * =========================================================================================
     * */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();//哈希表
        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];//当前元素
            int b = target - a;//target-a
            if (map.containsKey(b)) {
                //如果存在差值，那么就返回当前元素索引和哈希表b元素的索引组成的数组
                return new int[]{i, map.get(b)};
            } else {
                //没找到，那么就将当前元素作为key，索引作为值存入哈希表
                map.put(a, i);
            }
        }
        return null;
    }
}
