import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 21:13
 */
/*
leetcode242
给定两个字符串 s 和 t ，编写一个函数来判断 t 是否是 s 的字母异位词。

注意：若 s 和 t 中每个字符出现的次数都相同，则称 s 和 t 互为字母异位词。



示例 1:

输入: s = "anagram", t = "nagaram"
输出: true
示例 2:

输入: s = "rat", t = "car"
输出: false
* */
public class Leetcode242 {
    /*
     * 解题思路：
     * ---核心思想：将给定的两个字符串变成字符数组，并比较是否相同即可
     * ---优化：将从字符串提取字符的方法charAt()，变成先将字符串变成字符数组，然后遍历字符数组
     * ---的方法将字符放入指定的数组位置中，效率会更加好
     * ==============================================================================
     * */
    public boolean isAnagram(String s, String t) {
        return Arrays.equals(stringToArray(s), stringToArray(t));
    }

    public int[] stringToArray(String s) {
        int[] array = new int[26];//存放26字符的数组
        char[] chars = s.toCharArray();
        for (char c : chars) {
            array[c - 97]++;
        }
        return array;
    }
}
