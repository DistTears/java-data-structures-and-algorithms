/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-19
 * Time: 9:16
 */
/*
leetcode583. 两个字符串的删除操作
给定两个单词 word1 和 word2 ，返回使得 word1 和  word2 相同所需的最小步数。

每步 可以删除任意一个字符串中的一个字符。



示例 1：

输入: word1 = "sea", word2 = "eat"
输出: 2
解释: 第一步将 "sea" 变为 "ea" ，第二步将 "eat "变为 "ea"
示例  2:

输入：word1 = "leetcode", word2 = "etco"
输出：4
* */
public class leetcode583 {
    /*
     * 核心思想：由题可知，要求的最终结果是两个字符串被删除字符的总数目
     * ---那么我们可以适用求最长公共子序列的动态规划问题，求出两个字符串的最长公共子序列，
     * ---最后，用两个字符串的总长度-2*最长公共子序列的长度，就是最少删除的字符数目
     * ===========================================================================
     * */
    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        char[] chars1 = text1.toCharArray();
        char[] chars2 = text2.toCharArray();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            char c1 = chars1[i - 1];
            for (int j = 1; j <= n; j++) {
                char c2 = chars2[j - 1];
                if (c1 == c2) {
                    //字符相同
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    //字符不相同
                    dp[i][j] = Integer.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return m + n - 2 * dp[m][n];
    }

    public static void main(String[] args) {

    }
}
