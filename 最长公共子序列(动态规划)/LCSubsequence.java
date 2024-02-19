/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-18
 * Time: 21:26
 */
/*
leetcode1143
 * 最长公共子序列问题简述：
 * 给定两个字符串 abxyz 和 abcxyz ，求的它们最长的公共子序列的长度， abz是abxyz的子序列，但是azb不是
 * ============================================================================================
 * 核心思想： - 第一个字符串的字符作为行，第二个字符串的字符作为列
 * ---首先，创建一个二维数组，作为缓存数组(动态规划核心思想1)，并以两个字符串长度+1作为其行和列的大小(目的是处理i和j为0的时候)
 * ---然后，推导表格如下：
 *     a  b  x  y  z
 *   0 0  0  0  0  0
 * a 0 1  1  1  1  1
 * b 0 1  2  1  1  1
 * x 0 1  2  3  1  1
 * y 0 1  2  3  4  4
 * z 0 1  2  3  4  5
 * ==========================================================
 * ---由上可将大问题转换为子问题，并得出推导公式：
 * ---if(字符不相同) 选择上一列或则上一行最大的那个值
 * ---if(字符相同) 赋值上一列上一行的值+1
 * ---最后，最长公共子序列的长度就是最后一个元素的值的大小
 * ==============================================================
 * */

public class LCSubsequence {
    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    //字符相同
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    //字符不相同
                    dp[i][j] = Integer.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abxyz", "abcxyz"));
    }
}
