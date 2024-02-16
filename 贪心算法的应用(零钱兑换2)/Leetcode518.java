import java.util.Arrays;
import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-06
 * Time: 19:44
 */
/*
leetcode518
给你一个整数数组 coins 表示不同面额的硬币，另给一个整数 amount 表示总金额。

请你计算并返回可以凑成总金额的硬币组合数。如果任何硬币组合都无法凑出总金额，返回 0 。

假设每一种面额的硬币有无限个。

题目数据保证结果符合 32 位带符号整数。



示例 1：

输入：amount = 5, coins = [1, 2, 5]
输出：4
解释：有四种方式可以凑成总金额：
5=5
5=2+2+1
5=2+1+1+1
5=1+1+1+1+1
示例 2：

输入：amount = 3, coins = [2]
输出：0
解释：只用面额 2 的硬币不能凑成总金额 3 。
示例 3：

输入：amount = 10, coins = [10]
输出：1
* */
public class Leetcode518 {
    /*
     * 核心思想：采用贪心算法
     * ============================================================================
     * */
    /*
     * 方法作用：间接调用递归方法解决问题
     * 参数1：表示要凑的金额
     * 参数2：表示拥有的面值数组
     * ============================================================================
     * */
    public int change(int amount, int[] coins) {
        LinkedList<Integer> stack = new LinkedList<>();//栈空间
        //将面值数组从大到小排列，叫做顺序的优化
        //使用流将coins数组，从小到大排列并收集重新赋值给coins数组
        coins = Arrays.stream(coins).boxed().sorted((o1, o2) -> o2 - o1).mapToInt(Integer::intValue).toArray();
        return rec(0, coins, amount, stack, true);
    }

    /*
     * 方法作用：通过暴力递归的方法，解决上述问题
     * 参数1：表示金额面值的索引
     * 参数2：表示金额面值的数组
     * 参数3：表示当前剩余金钱的金额
     * 参数4：满足条件的面值组合的栈空间
     * 参数5：判断此时处理的是否是第一组数据
     * return：返回次数
     * 方法实现：
     * ---1.当剩余的金额为0的时候，return 1
     * ---2.当剩余的金额<0的时候，说明此时无解，return 0
     * ---3.当剩余的金额>0的时候，说明此时还有金额剩余，那么就以此时金额的索引为循环的条件
     * ---递归再次调用该方法，改变剩余金额参数，让其减去当前面值
     * ===================================================================================
     * */
    private int rec(int index, int[] coins, int amount, LinkedList<Integer> stack, boolean first) {
        int count = 0;//默认满足要求面值组合的个数为0
        if (!first) {
            //如果此时的数据非第一组数据rec(1，5),那么就将此时的面值放入栈空间中
            stack.push(coins[index]);
        }
        if (amount == 0) {
            //那么打印出满足要求的面值组合
            System.out.println("有解" + ":" + stack);
            count = 1;//有解的情况
        } else if (amount < 0) {
            //如果此时的栈空间不为空，那么打印出满足要求的面值组合
            System.out.println("无解" + ":" + stack);
            count = 0;//无解的情况
        } else {
            for (int i = index; i < coins.length; i++) {
                //以此时所处面值的索引开始，继续递归
                count += rec(i, coins, amount - coins[i], stack, false);
            }
        }
        if (!stack.isEmpty()) {
            //并删去栈顶元素，最后一个加入的元素
            stack.pop();
        }
        return count;
    }

    public static void main(String[] args) {
        Leetcode518 leetcode518 = new Leetcode518();
        leetcode518.change(5, new int[]{1, 2, 5});
        System.out.println("===========================================================");
        leetcode518.change(3, new int[]{2});
        System.out.println("===========================================================");
        leetcode518.change(10, new int[]{10});
    }
}
