import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 19:22
 */
/*
 * leetcode15 - 三数之和
给你一个整数数组 nums ，判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != k ，同时还满足 nums[i] + nums[j] + nums[k] == 0 。请

你返回所有和为 0 且不重复的三元组。

注意：答案中不可以包含重复的三元组。





示例 1：

输入：nums = [-1,0,1,2,-1,-4]
输出：[[-1,-1,2],[-1,0,1]]
解释：
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
注意，输出的顺序和三元组的顺序并不重要。
示例 2：

输入：nums = [0,1,1]
输出：[]
解释：唯一可能的三元组和不为 0 。
示例 3：

输入：nums = [0,0,0]
输出：[[0,0,0]]
解释：唯一可能的三元组和为 0 。
* =======================================================================================
* 核心思想： - 排序+回溯+双指针 ->递归算法三数之和转两数之和
* =====================================================================================
* 算法步骤： - 在初始方法里
* ---1.首先，创建好用于收集不同结果的嵌套List集合
* ---2.其次，对数组进行排序---用于递归中处理数据重复的情况
* ---3.调用递归算法
* --------------------------------------------------------
* 算法步骤 - 在递归算法中
* ---前提参数条件：
* ---1.变量n：要抽取的数据个数n
* ---2.变量i：左指针
* ---3.变量j：右指针
* ---4.数组nums：给定的数据数组nums
* ---5.变量target：初始为0，
* ---6.集合stack：用于收集满足条件的三个数据
* ---7.集合res：用于收集最终的所有结果
* ---步骤：
* ---1.递归的出口，当n=2的时候，此时调用两数之和的方法，并return
* ---2.以k作为循环，初始值为i，到j变量，首先，进行去重操作：判断当前k和k-1的值是否相同，如果相同，那么进入下一次循环
* ---(因为如果此处k的值和k-1的值相同的话，那么k-1处的相同的值一定被固定过了，并且其他两个数据一定参与过，所以会有重复)
* ---3.走到这，说明当前数据前面没有被重复固定，那么就将该数据加入stack变量中进行固定，并深入递归
* ---参数n更新为n-1，参数i更新为k+1，其他不变
* ---4.递归结束，开始回溯，将stack中固定的值删除
* --------------------------------------------------------
* 算法步骤 - 在两数之和算法中
* ---前提参数条件：
* ---1.变量i：左指针
* ---2.变量j：右指针
* ---3.数组nums：给定的数据数组nums
* ---4.变量target：于递归算法中可与stack固定值和为0的值
* ---5.集合stack：用于收集满足条件的两个数据，其中已经具有一个固定的数据
* ---6.集合res：用于收集最终的所有结果
* ---步骤：
* ---在两数之和的双指针中的找到了进行修改
* ---当else，两数之和等于target的时候，说明找到了那两个数据，那么就创建一个集合，将stack固定的值和i和j对应的数据添加入
* ---这个集合当中，然后，再将其加入res嵌套集合当中。
* ---然后，由于此题找到不止一个组合，那么继续j--,i++继续缩小范围(为什么j--,i++，因为当前数组是排序后的，只有都变化才可能再次满足target和)
* ---当然，如果此时i-1和i仍然相同，那么继续i++,j变量同理
* ===========================================================================================
 * */
public class Leetcode15 {
    public List<List<Integer>> threeSum(int[] nums) {
        //创建嵌套集合
        List<List<Integer>> res = new LinkedList<>();
        //数组排序
        Arrays.sort(nums);
        //递归算法
        dfs(3, 0, nums.length - 1, nums, 0, new LinkedList<>(), res);
        return res;
    }

    private void dfs(int n, int i, int j, int[] nums, int target, LinkedList<Integer> stack, List<List<Integer>> res) {
        //递归跳出的条件，如果n==2的时候，进行两数之和处理
        if (n == 2) {
            //两数之和
            threeSum2(i, j, target, nums, stack, res);
            return;
        }
        //以k为循环变量，初始值为i，到j进行循环
        for (int k = i; k < j; k++) {
            if (k > i && nums[k] == nums[k - 1]) {
                //去重处理
                continue;
            }
            //将当前k值固定
            stack.add(nums[k]);
            dfs(n - 1, k + 1, j, nums, target - nums[k], stack, res);
            //回溯
            stack.removeLast();
            //回溯完毕
        }
    }

    private void threeSum2(int i, int j, int target, int[] nums, LinkedList<Integer> stack, List<List<Integer>> res) {

        while (i < j) {
            int sum = nums[i] + nums[j];
            if (sum < target) {
                i++;
            } else if (sum > target) {
                j--;
            } else {
                //找到了那两个数据
                LinkedList<Integer> list = new LinkedList<>(stack);
                list.add(nums[i]);
                list.add(nums[j]);
                res.add(list);
                i++;
                j--;
                while (i < j && nums[i] == nums[i - 1]) {
                    i++;
                }
                while (i < j && nums[j] == nums[j + 1]) {
                    j--;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(new Leetcode15().threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}
