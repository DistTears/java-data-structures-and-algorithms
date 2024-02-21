/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 16:17
 */
/*
 * leetcode14 - 最长公共前缀
 编写一个函数来查找字符串数组中的最长公共前缀。

如果不存在公共前缀，返回空字符串 ""。



示例 1：

输入：strs = ["flower","flow","flight"]
输出："fl"
示例 2：

输入：strs = ["dog","racecar","car"]
输出：""
解释：输入不存在公共前缀。

 * ==========================================================================================
 * 核心思想 - 双指针
 * 解题思路：
 * ---将给定的每个字符串按照头对其的方式，进行竖向排列，并定义两个指针i和j一个表示行变量，一个表示列变量
 * ---外层循环以i为变量变量给定的第一个字符串，内层循环以j为变量遍历判断竖向的每一个字符是否相等
 * ---1.如果相等，那么就不做处理继续遍历向后进行
 * ---2.如果遇到不相等的，那么就以此时i索引为末尾去截取第一个字符串，截取的字符串就是公共前缀
 * ---3.如果遇到有字符串的长度正好等于i那么说明此字符串已经不够，i之前的就是公共前缀
 * ---4.除了以上情况，就是第一个字符串不够长，而且该字符串全部都是公共前缀，直接return 该字符串
 * */
public class Leetcode14 {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];//提取第一个字符串
        //以第一个字符串的长度，i变量作为外层循环
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);//表示第一个字符串中的i索引字符
            for (int j = 1; j < strs.length; j++) {
                //以数组的长度，j变量作为内层循环
                String str = strs[j];//其他字符串
                if (str.length() == i || str.charAt(i) != c) {
                    //如果不相等或者遇到其他字符串长度等于i
                    return new String(first.toCharArray(), 0, i);
                }
            }
        }
        //当走到这，说明第一个字符串太短，那么本身就是公共前缀
        return first;
    }

    public static void main(String[] args) {

    }
}
