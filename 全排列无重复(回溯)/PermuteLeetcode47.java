import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 10:01
 */
/*
 * leetcode46 - 全排列问题
 给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。



示例 1：

输入：nums = [1,2,3]
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
示例 2：

输入：nums = [0,1]
输出：[[0,1],[1,0]]
示例 3：

输入：nums = [1]
输出：[[1]]

 * ======================================================================================
 * 核心思想 - 回溯算法：
 * 全排列的步骤：
 * ---前提：需要使用递归算法，递归算法的三个参数分别是1.给定的要排列的数组，2.boolean类型的判断1中元素是否被固定的数组
 * ---3.一个集合栈，用于存储当所有元素参与排列后的一个结果 4.题目要求返回一个嵌套集合，这个参数就是此嵌套集合
 * ---步骤：
 * ---1.首先，递归算法的终止条件就是，既然要把给定的元素全排列，那么排列后3集合栈中元素的个数必须等于给定数组中元素的个数
 * ---此时，将该集合栈存入4参数嵌套集合中
 * ---2.然后，循环遍历给定的数组，从0开始直到数组结尾
 * ---3.在循环内部，首先，将索引对应的数字压入栈中，并将其对应的boolean数组设置为固定，
 * ---4.其次，开始递归调用，在递归调用中，上述已经固定好了1这个数字，第二次递归1已经被固定，那么直接跳过，开始固定2
 * ---，固定2后再一次进入递归，1，2跳过，开始固定3
 * ---5.由上述分析，可知，在递归结束后，第一组数据排列完毕后，我们要回溯，将集合栈中的元素删除，而且还要将其对应的固定值
 * ---设置为false
 * ---6.第一轮排列结束回溯后，3被从集合栈中删除，并设置为不固定，再回溯，2被从集合栈中是你出，并设置为不固定
 * ---，此时本次循环才循环到2，集合栈中只剩下1，继续向下循环3，添加入集合中，设置为固定，集合栈中就有1，3，进入递归后
 * ---就会再次进入循环，1，3固定跳过，剩下2加入，排列完毕，1，3，2
 * ================================================================================================
 * */
public class PermuteLeetcode47 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> lists = new ArrayList<>();
        dfs(nums, new LinkedList<>(), new boolean[nums.length], lists);
        return lists;
    }

    /*
    * 方法参数说明：
    * 前提：需要使用递归算法，递归算法的三个参数分别是1.给定的要排列的数组，
    * 2.boolean类型的判断1中元素是否被固定的数组
       3.一个集合栈，用于存储当所有元素参与排列后的一个结果
       * 4.题目要求返回一个嵌套集合，这个参数就是此嵌套集合
       * =========================================================================================
    * */
    private void dfs(int[] nums, LinkedList<Integer> stack, boolean[] booleans, List<List<Integer>> lists) {
        if (stack.size() == nums.length) {
            //递归的出口，此时排列完毕，将此放入嵌套集合中
            if (!lists.contains(new LinkedList<>(stack))) {
                lists.add(new LinkedList<>(stack));
            }

        }
        //循环遍历nums数组
        for (int i = 0; i < nums.length; i++) {
            if (!booleans[i]) {
                //如果此元素未被固定，那么将其压入栈，并设置为固定
                stack.push(nums[i]);
                booleans[i] = true;
                //开始深入递归
                dfs(nums, stack, booleans, lists);
                //递归完毕，开始回溯，将此元素弹出栈，并设置为未固定
                stack.pop();
                booleans[i] = false;
                //回溯完毕
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(new PermuteLeetcode47().permute(new int[]{1, 3, 1}));
    }
}
