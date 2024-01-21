import java.util.HashSet;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 21:06
 */
/*
Leetcode136
给你一个 非空 整数数组 nums ，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。

你必须设计并实现线性时间复杂度的算法来解决此问题，且该算法只使用常量额外空间。



示例 1 ：

输入：nums = [2,2,1]
输出：1
示例 2 ：

输入：nums = [4,1,2,1,2]
输出：4
示例 3 ：

输入：nums = [1]
输出：1
* */
public class Leetcode136 {
    /*
     * 解题思路1：
     * ---核心思想：利用set集合中add()方法的返回值，我们可以将返回值为false的时候，说明set集合中已经存在该元素
     * ---那么就set集合中的该元素删除即可，那么最后剩下的一定是唯一的元素
     * =================================================================================
     * */
    public int singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();//哈希表
        for (int num : nums) {
            if (!set.add(num)) {
                set.remove(num);
            }
        }
        return (int) set.toArray()[0];
    }

    /*
     * 解题思路2：
     * ---核心思想：一个数字 ^ 上本身是 0 0 ^ 任何数字，都是数字本身
     * ---那么我们就可以遍历数组，从第一个元素开始^后面的每一个元素，那么最后，剩下的
     * ---一定是唯一的元素
     * ==================================================================================
     * */
    public int singleNumber2(int[] nums) {
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            ans = ans ^ nums[i];
        }
        return ans;
    }
}
