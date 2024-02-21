/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 16:54
 */
/*
 * leetcode5 - 最长回文子串
给你一个字符串 s，找到 s 中最长的回文子串。

如果字符串的反序与原始字符串相同，则该字符串称为回文字符串。



示例 1：

输入：s = "babad"
输出："bab"
解释："aba" 同样是符合题意的答案。
示例 2：

输入：s = "cbbd"
输出："bb"
* =========================================================================================
* 核心思想 - 中心开花思想
* 解题步骤： - 如下注释
* ========================================================================================
 * */
public class Leetcode5 {
    static int left;//表示最长回文串的左索引
    static int right;//表示最长回文串的右索引

    /*
     * 方法作用：向中心开花的方法不停的输送中心值，从而找到最长的那个回文子串
     * 参数：给定的字符串
     * */
    public String longestPalindrome(String s) {
        //由于此处的left和right是静态的所以这里调用前要赋予0
        left = 0;
        right = 0;
        char[] chars = s.toCharArray();
        //遍历字符串，将每一个字符都设置为中心值
        for (int i = 0; i < chars.length - 1; i++) {
            find(s, i, i);
            find(s, i, i + 1);//上述两种处理一个都不能少
        }
        return new String(chars, left, right - left + 1);
    }

    /*
     * 方法作用：根据给定的i和j中间值，在字符串中找到最长的那个回文子串，并根据长度更新left和right
     * 参数1：给定的字符串
     * 参数2：整形变量i：
     * 参数3：整形变量j：
     * 返回值：无
     * 方法实现：
     * ---首先，以i>=0&&j<s.length()&&i索引的字符==j索引的字符为条件使用while循环
     * ---不停的i--，j++去找到那个满足要求的最长的回文子串
     * ---然后，在while循环后，此时由于已经不是回文串，而上一次一定是回文串，所以此处要恢复回文子串i++,j--
     * ---最后根据j-i+1是否大于right-left+1进行更新left和right
     * ==================================================================================
     * */
    private void find(String s, int i, int j) {
        char[] chars = s.toCharArray();
        while (i >= 0 && j < s.length() && chars[i] == chars[j]) {
            //寻找回文子串
            i--;
            j++;
        }
        //此处不再是回文子串，要恢复回文子串
        j--;
        i++;
        //如果此时回文子串长度更长，则更新left和right
        if (j - i + 1 > right - left + 1) {
            left = i;
            right = j;
        }

    }

    public static void main(String[] args) {
        System.out.println(new Leetcode5().longestPalindrome("babad"));
        System.out.println(new Leetcode5().longestPalindrome("cbbd"));
    }
}
