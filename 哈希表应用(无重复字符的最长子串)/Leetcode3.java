import java.util.HashMap;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 18:26
 */

/*
leetcode3
给定一个字符串 s ，请你找出其中不含有重复字符的 最长子串 的长度。



示例 1:

输入: s = "abcabcbb"
输出: 3
解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
示例 2:

输入: s = "bbbbb"
输出: 1
解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
示例 3:

输入: s = "pwwkew"
输出: 3
解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
     请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
* */
public class Leetcode3 {
    /*
     * 解题思路：
     * ---1.首先，创建两个指针变量，begin和end，创建一个空的哈希表HashMap
     * ---2.然后，使用循环让end变量向后走，并使用map.containsKey()判断当前元素是否已经存在哈希表中
     * ---3.如果存在，那么就使用get()方法找到之前重复元素的索引，并让begin指针变量，移动到该索引+1的位置上(
     * 此移动的位置要和当前begin的大小比较，如果小则不赋值，如果大则赋值，总之begin不能再往回走)
     * ---并将该重复元素在哈希表中存入的value进行更新
     * ---4.如果不存在，那么就将该元素作为key，索引作为value，存入哈希表中，
     * ---5.最后，求出end-begin+1也就是不重复字符子串的长度，并与之前的求取最大的那个，并返回
     * ===========================================================================================
     * */
    public int lengthOfLongestSubstring(String s) {
        int begin = 0;//前指针
        int maxLen = 0;//最长子串长度
        HashMap<Character, Integer> map = new HashMap<>();//哈希表
        for (int end = 0; end < s.length(); end++) {//后指针
            char ch = s.charAt(end);//抽取end指向的字符ch
            if (map.containsKey(ch)) {
                //如果哈希表存在该字符，那么就移动begin指针变量
                begin = Math.max(begin, map.get(ch) + 1);//移动begin
                map.put(ch, end);//更新value
            } else {
                //如果哈希表不存在该字符，那么就将该字符作为key，索引作为值存入哈希表
                map.put(ch, end);
            }
            //然后，更新最长子串长度
            maxLen = Math.max(maxLen, end - begin + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(new Leetcode3().lengthOfLongestSubstring("abba"));
    }
}
