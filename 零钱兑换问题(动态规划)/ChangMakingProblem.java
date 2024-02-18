/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-18
 * Time: 11:01
 */
/*
 * 零钱兑换问题 -
 * 具有三个面值的硬币 1 2 5 要求搭配硬币满足5分，求怎么样搭配硬币的个数最小
 * =================================================================================
 * 在这里我们可以把零钱兑换问题中的：
 * 硬币面值 = 等价于物品重量
 * 硬币满足5分 = 等价于背包容量
 * 求得硬币个数 = 等价于物品价值(只不过价值只能为1)
 * ================================================================================
 * */
public class ChangMakingProblem {
    /*
     * 方法作用：动态规划实现零钱兑换问题
     * 参数1：硬币面值数组
     * 参数2：总金额
     * return：如果能找到最小的硬币个数则返回其硬币个数，否则return -1
     * 方法实现：使用动态规划的两步实现
     * ==============================================================================
     * */
    public int coinChange(int[] coins, int amount) {
        //动态规划的第二步：创建缓存数组
        int[][] dp = new int[coins.length][amount + 1];
        //动态规划的第一步：将总金额搭配，分解成多个小金额搭配：
        //数组的行表示面值，数组的列表示从0分到11分的各个面值的搭配
        //1.首先，将初始化第一行的面值搭配
        for (int i = 1; i < amount + 1; i++) {
            if (i >= coins[0]) {
                //总金额大于面值，放得下，则找到减去该面值后剩余面值所放金额并+1
                dp[0][i] = dp[0][i - coins[0]] + 1;
            } else {
                //否则，放不下，赋予amount+1的值,因为Integer.MAX_VALUE的值是+1后会溢出出现负数
                dp[0][i] = amount + 1;
            }
        }
        //2.然后，根据第一行，去处理其他行的所放面值
        for (int i = 1; i < coins.length; i++) {
            for (int j = 1; j < amount + 1; j++) {
                if (j >= coins[i]) {
                    //如果总金额大于当前面值，那么就找到减去该面值后剩余面值所放金额并+1，并取上层硬币个数的最小的那个
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - coins[i]] + 1);
                } else {
                    //否则，保持上层不变
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        //返回值就是如果最后一个硬币个数大于amount+1，那么说明没有面值可以凑够return -1
        return dp[coins.length - 1][amount] < amount + 1 ? dp[coins.length - 1][amount] : -1;
    }

    public static void main(String[] args) {
        System.out.println(new ChangMakingProblem().coinChange(new int[]{1, 2, 5}, 11));
        System.out.println(new ChangMakingProblem().coinChange(new int[]{2}, 3));
    }
}
