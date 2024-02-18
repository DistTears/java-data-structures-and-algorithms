/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-18
 * Time: 19:38
 */
/*
 * 钢条切割问题的问题描述：
 * 给你不同长度的钢条对应的不同价值：
 * 0 1 2 3 4 5   6  7  8  9 10
 * 0 1 5 8 9 10 17 17 20 24 30
 * ------------------------------------------
 * 然后给你一条钢丝的总长度，问切割该钢丝的最大的总价值是多少？
 * */
public class CutRodProblem {
    /*
     * 核心思想：动态规划 - 处理此问题
     * 动态规划的核心1：创建一个缓存二维数组dp，用于表示钢丝在切割不同长度时候的价值
     * 动态规划核心2：大问题分解成小问题，将一根钢丝分解为多个长度的小钢丝计算价值
     * ---比如：一个给一个钢丝为长度为4 那么就有：行表示钢丝切割的单位长度 列表示钢丝的长度
     *     0  1    2    3    4
     * 1      1    11   111  1111
     *
     * 2      1    11   111  1111
     *             2    21   211
     *                       22
     * 3      1    11   111  1111
     *             2    21   211
     *                  3    22
     *                       31
     *
     * 4
     * ========================================================================
     * */
    public static int cut(int[] values, int n) {
        int[][] dp = new int[values.length][n + 1];
        for (int i = 1; i < values.length; i++) {
            for (int j = 0; j < n + 1; j++) {
                if (j >= i) {
                    //放得下
                    dp[i][j] = Integer.max(dp[i - 1][j], values[i] + dp[i][j - i]);
                } else {
                    //放不下
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[values.length - 1][n];
    }

    public static void main(String[] args) {
        System.out.println(cut(new int[]{0, 1, 5, 8, 9, 10}, 4));
    }
}
