import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 14:37
 */
/*
 * leetcode40 - 组合总和II
给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。

candidates 中的每个数字在每个组合中只能使用 一次 。

注意：解集不能包含重复的组合。



示例 1:

输入: candidates = [10,1,2,7,6,1,5], target = 8,
输出:
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]
示例 2:

输入: candidates = [2,5,2,1,2], target = 5,
输出:
[
[1,2,2],
[5]
]
 =============================================================================================
 * 本题相对于组合之和I来说的区别是：
 * 1.本题中数组中的数据不再被允许重复使用，只允许被使用一次
 * 2.本体中因为给定的数组中的数据具有重复，所以，结果也可能会重复，但是最终的组合中不允许出现重复的情况
 * ============================================================================================
 * 更改修复思路： - 1.修复数据被重复使用的问题
 * ---在循环遍历深入递归中，我们原来的第一个参数是i，而i的初始值是start变量，所以，在递归中还会再次用到start变量
 * ---因此会产生重复数据被使用的现象，我们可以将其改成i+1，这样就不会再出现数据重复
 * 更改修复思路： - 2.修复结果中出现重复组合的问题
 * ---因为题目给定的数组中会出现重复的数据，所以结果中也会出现重复组合的结果，那么我们可以创建一个boolean数组
 * ---用于固定每个元素，而解决这个问题的思路就是，将数组进行排序，相同的数据就会放在相邻的位置，
 * ---那么我们在递归前就可以判断，如果当前数据和之前数据相同，而且之前的数据未被固定，那么此情况就就不能被使用
 * ---因为前一个数据与其相同，而且没被固定的话，那么说明前一个数据已经被使用过，那么该数据与其相同，再一次递归
 * ---就一定会出现相同的组合，所以，当出现这种情况，我们直接进入下一次循环即可
 * ============================================================================================
 * */
public class CombinationLeetcode40 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //嵌套集合
        List<List<Integer>> res = new LinkedList<>();
        Arrays.sort(candidates);
        //判断是否被访问的数组
        //递归算法
        dfs(0, candidates, new boolean[candidates.length], target, new LinkedList<>(), res);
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
    private void dfs(int start, int[] candidates, boolean[] visted, int target, LinkedList<Integer> stack, List<List<Integer>> res) {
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
            if (i > 0 && (candidates[i - 1] == candidates[i]) && !visted[i - 1]) {
                //这个时候
                continue;
            }
            visted[i] = true;
            //将此数据加入
            stack.add(candidate);
            //递归
            dfs(i + 1, candidates, visted, target - candidate, stack, res);
            //回溯
            stack.removeLast();
            visted[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new CombinationLeetcode40().combinationSum(new int[]{10, 1, 2, 7, 6, 1, 5}, 8));
    }

}
