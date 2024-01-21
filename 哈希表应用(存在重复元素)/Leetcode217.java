import java.util.HashSet;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 20:42
 */
/*
Leetcode217
给你一个整数数组 nums 。如果任一值在数组中出现 至少两次 ，返回 true ；如果数组中每个元素互不相同，返回 false 。


示例 1：

输入：nums = [1,2,3,1]
输出：true
示例 2：

输入：nums = [1,2,3,4]
输出：false
示例 3：

输入：nums = [1,1,1,3,3,4,3,2,4,2]
输出：true
  */
public class Leetcode217 {
    /*
     * 解题思路：
     * ---核心思想：在HashSet类中的add()方法中，当如果add添加的元素在set集合中存在了，那么此方法
     * ---会返回false，如果不存在，那么将元素添加入set集合中，并返回true
     * ---所以，我们只需要遍历数组，将数组中的元素添加到set集合中，如果返回false，那么
     *  ---说明数组中有重复的元素，返回true，否则返回false
     * ======================================================================================
     * */
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();//创建哈希表
        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }
}
