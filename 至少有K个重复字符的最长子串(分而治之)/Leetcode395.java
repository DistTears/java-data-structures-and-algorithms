/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-19
 * Time: 21:06
 */
/*
* leetcode395
给你一个字符串 s 和一个整数 k ，请你找出 s 中的最长子串， 要求该子串中的每一字符出现次数都不少于 k 。返回这一子串的长度。

如果不存在这样的子字符串，则返回 0。



示例 1：

输入：s = "aaabb", k = 3
输出：3
解释：最长子串为 "aaa" ，其中 'a' 重复了 3 次。
示例 2：

输入：s = "ababbc", k = 2
输出：5
解释：最长子串为 "ababb" ，其中 'a' 重复了 2 次， 'b' 重复了 3 次。
* ===================================================================================
* 核心思想： - 分而治之，不停的递归切割字符串中字符次数<的部分，将字符串分成两部分，
* ---1.首先，记录给定的字符串中每一个字符出现的次数，并记录在一维数组中
* ---2.然后，再次遍历字符串，并根据一维数组记录的次数，将<k的字符，进行切割
* ---注意：在切割之前，要定义一个j变量，初始值是i变量+1，遇到的字符如果对应次数<k，那么继续向后走
* ---3.递归处理分割后的两段字符串，并返回其中长度最大的那个字符串的大小，一段是substring(0,i)，一段是substring(j)
* ---4.要注意递归终止的条件有两种 1.在开头就要判断字符串的长度是否<k，若是那么直接return 0，此字符串不满足条件，
* ---到结尾的时候，能走到这，说明该字符串符合条件，返回该字符串的长度即可
* ===============================================================================================
* */
public class Leetcode395 {
    public int longestSubstring(String s, int k) {
        if (s.length() < k) {
            //递归终止的一个条件
            return 0;
        }
        int[] dp = new int[26];//记录给定字符串中字符出现的次数
        char[] chars = s.toCharArray();//转换为字符数组更高效
        for (char c : chars) {
            dp[c - 'a']++;//记录次数
        }
        for (int i = 0; i < chars.length; i++) {
            //再次遍历，开始分割字符串
            char c = chars[i];//记录字符
            int count = dp[c - 'a'];//抽取该字符出现的次数
            if (count > 0 && count < k) {
                int j = i + 1;//j变量去寻找后面不符合的字符结尾
                while (j < chars.length && dp[chars[j] - 'a'] < k) {
                    j++;//继续寻找
                }
                //走到这，处理另外两段字符串
                return Integer.max(longestSubstring(s.substring(0, i), k),
                        longestSubstring(s.substring(j), k));
            }

        }
        //走到这说明，该字符串满足条件
        return s.length();
    }
}
