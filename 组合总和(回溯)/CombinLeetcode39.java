import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 11:30
 */
/*
* leetcode39 - 组合总数问题
给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。

candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。

对于给定的输入，保证和为 target 的不同组合数少于 150 个。



示例 1：

输入：candidates = [2,3,6,7], target = 7
输出：[[2,2,3],[7]]
解释：
2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
7 也是一个候选， 7 = 7 。
仅有这两种组合。
示例 2：

输入: candidates = [2,3,5], target = 8
输出: [[2,2,2,2],[2,3,3],[3,5]]
示例 3：

输入: candidates = [2], target = 1
输出: []

 * =============================================================================================
 * 核心思想： - 回溯算法 - 递归算法
 * ---递归算法的参数前提条件：
 * ---1.start变量： - 在组合中的递归算法中一般都会有此变量，为了防止组合中出现12，21类似重复的情况
 * ---2.candiaates数组 - 存储多个数字的数组
 * ---3.target - 目标值，题目要求就是在2数组中使用里面的元素，要求其和满足target(元素可重复)
 * ---4.list - 存储满足条件的集合
 * ---5.res - 嵌套集合
 * =============================================================================================
 * 步骤：略，
 * =======
*
* */
public class CombinLeetcode39 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //嵌套集合
        List<List<Integer>> res = new LinkedList<>();
        //递归算法
        dfs(0, candidates, target, new LinkedList<>(), res);
        return res;
    }

    /*
    * 递归算法的参数说明：
    * 1.start变量： - 在组合中的递归算法中一般都会有此变量，为了防止组合中出现12，21类似重复的情况
      2.candiaates数组 - 存储多个数字的数组
      3.target - 目标值，题目要求就是在2数组中使用里面的元素，要求其和满足target(元素可重复)
      4.list - 存储满足条件的集合
      5.res - 嵌套集合
      * ====================================================================================
    * */
    private void dfs(int start, int[] candidates, int target, LinkedList<Integer> stack, List<List<Integer>> res) {
        if (target < 0) {
            //递归的出口1，当剩余的数<0，说明此结果不符合条件
            return;
        }
        if (target == 0) {
            //递归的出口2，当剩余的数==0，说明此结果符合条件
            res.add(new LinkedList<>(stack));
            return;
        }
        //以start为开始条件，进行循环
        for (int i = start; i < candidates.length; i++) {
            //提取当前数据
            int candidate = candidates[i];
            //进行剪枝操作 - 当下面要选择组合的数字已经比此时的剩余大，说明已经不符合条件，那么直接进行下次循环
            if (target < candidate) {
                continue;
            }
            //将此数据加入
            stack.add(candidate);
            //递归
            dfs(i, candidates, target - candidate, stack, res);
            //回溯
            stack.removeLast();
        }
    }

    public static void main(String[] args) {
        System.out.println(new CombinLeetcode39().combinationSum(new int[]{2, 2, 3}, 7));
        System.out.println(new CombinLeetcode39().combinationSum(new int[]{2, 3, 5}, 8));
    }
}
