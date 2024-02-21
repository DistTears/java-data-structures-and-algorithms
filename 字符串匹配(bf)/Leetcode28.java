/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 10:46
 */
/*
* leetcode28
给你两个字符串 haystack 和 needle ，请你在 haystack 字符串中找出 needle 字符串的第一个匹配项的下标（下标从 0 开始）。如果 needle 不是 haystack 的一部分，则返回  -1 。



示例 1：

输入：haystack = "sadbutsad", needle = "sad"
输出：0
解释："sad" 在下标 0 和 6 处匹配。
第一个匹配项的下标是 0 ，所以返回 0 。
示例 2：

输入：haystack = "leetcode", needle = "leeto"
输出：-1
解释："leeto" 没有在 "leetcode" 中出现，所以返回 -1 。
* ================================================================================================
* 字符串匹配 - bf算法
* 核心思想： - 双指针
* 解题步骤：
* ---1.首先，定义两个指针i和j指针并且初始化都为0，将给定的两个字符串转为字符数组提高遍历效率
* ---2.然后，以i为循环变量，直到<=要查找的字符串的长度 - 模式串的长度
* ---3.接着，在i的while循环内部以j为循环变量左for循环遍历，初始值为0
* ---4.在j的for循环内部，我们首先判断i+j的位置和j的位置如果不相同，那么就跳出循环break，否则i++
* ---5.直到for循环结束，在for循环结束后判断j的位置是否等于模式串的长度，如果等于，那么说明找到了匹配的字符串，返回i
* ---================================================================================================
* */
public class Leetcode28 {
    public int strStr(String haystack, String needle) {
        char[] chars1 = haystack.toCharArray();//查找串
        char[] chars2 = needle.toCharArray();//模式串
        int i = 0;//左指针
        int j = 0;//右指针
        while (i <= chars1.length - chars2.length) {
            for (j = 0; j < chars2.length; j++) {
                if (chars1[i + j] != chars2[j]) {
                    break;//遇到不一样的字符，进入下一个i++循环
                }
            }
            if (j == chars2.length) {
                //走到这说明j已经走到模式串的尽头，匹配成功
                return i;
            }
            i++;
        }
        return -1;
    }
}
