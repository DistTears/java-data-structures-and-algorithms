/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 18:52
 */

/*
leetcode 167 - 两数之和
给你一个下标从 1 开始的整数数组 numbers ，该数组已按 非递减顺序排列  ，请你从数组中找出满足相加之和等于目标数 target 的两个数。如果设这两个数分别是 numbers[index1] 和 numbers[index2] ，则 1 <= index1 < index2 <= numbers.length 。

以长度为 2 的整数数组 [index1, index2] 的形式返回这两个整数的下标 index1 和 index2。

你可以假设每个输入 只对应唯一的答案 ，而且你 不可以 重复使用相同的元素。

你所设计的解决方案必须只使用常量级的额外空间。


示例 1：

输入：numbers = [2,7,11,15], target = 9
输出：[1,2]
解释：2 与 7 之和等于目标数 9 。因此 index1 = 1, index2 = 2 。返回 [1, 2] 。
示例 2：

输入：numbers = [2,3,4], target = 6
输出：[1,3]
解释：2 与 4 之和等于目标数 6 。因此 index1 = 1, index2 = 3 。返回 [1, 3] 。
示例 3：

输入：numbers = [-1,0], target = -1
输出：[1,2]
解释：-1 与 0 之和等于目标数 -1 。因此 index1 = 1, index2 = 2 。返回 [1, 2] 。
=====================================================================================
核心思想 - 双指针
解题步骤：
---1.首先，定义两个指针i和j一个指向数组开头，一个指向数组结尾
---2.然后以j>i为循环的条件，
---3.在循环的内部，首先得到i和j对应的值的大小的和，并于给定的target值进行比较
---4.如果，大于target，那么j--
---5.小于target，i++
---6.等于target，break退出循环
---7.最后返回i和j索引组成的数组即可
============================================================================
* */
public class Leetcode167 {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;//左指针
        int j = numbers.length - 1;//右指针
        while (j > i) {
            int sum = numbers[i] + numbers[j];//和
            if (sum == target) {
                break;
            }
            if (sum > target) {
                j--;
            } else {
                i++;
            }
        }
        return new int[]{i + 1, j + 1};
    }
}
