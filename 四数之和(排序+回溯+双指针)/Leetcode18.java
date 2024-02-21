import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 9:05
 */
/*
 * leetcode18
 * 四数之和的写法与三数之和一致，将其参数3改为4即可
 * =====================================================================================
 * */
public class Leetcode18 {
    public List<List<Integer>> fourSum(int[] nums, long target) {
        //创建嵌套集合
        List<List<Integer>> res = new LinkedList<>();
        //数组排序
        Arrays.sort(nums);
        //递归算法
        dfs(4, 0, nums.length - 1, nums, target, new LinkedList<>(), res);
        return res;
    }

    private void dfs(int n, int i, int j, int[] nums, long target, LinkedList<Integer> stack, List<List<Integer>> res) {
        //递归跳出的条件，如果n==2的时候，进行两数之和处理
        if (n == 2) {
            //两数之和
            threeSum2(i, j, target, nums, stack, res);
            return;
        }
        //以k为循环变量，初始值为i，到j进行循环
        for (int k = i; k < j - (n - 2); k++) {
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

    private void threeSum2(int i, int j, long target, int[] nums, LinkedList<Integer> stack, List<List<Integer>> res) {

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
        System.out.println(new Leetcode18().fourSum(new int[]{1000000000, 1000000000, 1000000000, 1000000000}, -294967296));
    }

}
