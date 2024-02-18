/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-18
 * Time: 20:58
 */
/*
 * 最长公共子串的问题简述：
 * 给定两个子串abcdef 和defabc，求取子串中最长的那个子串的长度：它们的最长公共子串是def，长度为3。
 * ============================================================================
 * 动态规划的解决思路： - 第一个子串的字符作为列，第二个子串的字符作为行
 * ---那么就可以得到以下缓冲数组：
 *   a  b  c  d  e  f
 * d 0  0  0  1  0  0
 * e 0  0  0  0  2  0
 * f 0  0  0  0  0  3
 * a 1  0  0  0  0  0
 * b 0  2  0  0  0  0
 * c 0  0  3  0  0  0
 * ----------------------------------
 * 由以上缓冲数组我们可以得到其核心思想：
 * ---首先，我们创建一个二维数组作为缓冲数组(动态规划核心1)，用于记录重复子串的长度
 * ---其次，我们可以得到由大问题变为子问题的递推公式
 * ---if(字符相同) - dp[i][j] = dp[i-1][j-1]+1 if(字符不相同) dp[i][j] = 0
 * ---当然，如果i==0||j==0的时候，字符相同直接赋予1，
 * ---并且定义max变量，当字符相同的时候，如果此时dp数组位置的长度更大，那么更新max变量
 * ===================================================================================
 * */
public class Common {
    public static int getLong(String str1, String str2) {
        //定义一个二维数组作为缓冲数组
        int[][] dp = new int[str1.length()][str2.length()];
        //定义max变量，用于记录最长子串的长度
        int max = 0;
        //双层循环遍历两个字符串
        for (int i = 0; i < str1.length(); i++) {
            for (int j = 0; j < str2.length(); j++) {
                if (str1.charAt(i) == str2.charAt(j)) {
                    //如果两个字符相同，那么判断i和j是否为0
                    if (i == 0 || j == 0) {
                        //直接赋值1
                        dp[i][j] = 1;
                    } else {
                        //否则，赋值为i-1，j-1的数+1
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    }
                    //此时，判断max并更新
                    max = Integer.max(max, dp[i][j]);
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(getLong("abcdef", "dbfabc"));
    }
}
