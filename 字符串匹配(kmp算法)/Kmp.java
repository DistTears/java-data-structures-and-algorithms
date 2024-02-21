/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-21
 * Time: 11:34
 */
/*
 * Kmp算法的核心思想：
 * =======================================================================================
 * ---框架核心思想： - 在已知lps数组情况下的核心思想
 * ---1.首先，定义左指针i和右指针j，双指针，
 * ---2.然后以模式串的长度-j <= 查找串的长度 - i为while循环的条件(为什么？因为如果模式串的长度-j
 * <=查找串的长度-i，那么说明此时还未匹配成功，而且查找串所剩未查找的字符已经不足与到达模式串匹配，
 * ---循环应该结束，说明找不到匹配的字符串，return -1)。开启while循环
 * ---3.再while循环内部，首先是如果模式串j对应的字符和查找串i对应的字符匹配，那么就继续向下匹配i++，j++
 * ---4.如果不匹配，也分为两种情况:
 * ---(1).当j!=0的时候，此时可以使用lps数组，当j跳转到lps数组中索引为j-1位置的值，从而达到kmp算法的核心
 * ---(2).当i==0的时候，说明模式串和查找串从头就不一样，不能使用lps数组，只需i++，找到匹配的即可
 * ---5.当j的值等于模式串的长度的时候，说明找到了解，那么i-j的位置就是查找串中模式串的头索引
 * ---6.循环结束，说明走到这没找到，return -1
 * ===========================================================================================
 * ---lps数组构建思想： - lps数组的创建以模式串为基础，
 * ---1.首先创建lps数组，并创建i左指针初始化为1，j右指针初始化为0
 * ---2.然后，以i<查找串的长度为while的循环条件，建立while循环
 * ---3.在while循环的内部，如果i索引和j索引的数据相同，那么就在lps数组i索引的位置赋值为j+1，
 * ---4.如果i索引和j索引的数据不同，并且j==0为开头数据，那么无共同前后缀，长度为0，直接i++
 * ---5.如果i索引和j索引的数据不同，并且j!=0，那么有公共前后缀，并且该公共前后缀已被计算过
 * ---直接将j = lps[j-1]，即跳转到lps数组中索引为j-1位置的值，从而达到kmp算法的核心
 * ========================================================================================
 * */
public class Kmp {
    public int strStr(String haystack, String needle) {
        char[] chars1 = haystack.toCharArray();//查找串
        char[] chars2 = needle.toCharArray();//模式串
        int i = 0;//左指针
        int j = 0;//右指针
        while (chars2.length - j <= chars1.length - i) {
            if (chars1[i] == chars2[j]) {
                //匹配成功，继续往后匹配
                i++;
                j++;
            } else if (j != 0) {
                //匹配失败，而且需要用到lps数组
                j = lps(chars2)[j - 1];//将j更新lps数组中j-1索引处的值
            } else {
                //j==0,i++即可
                i++;
            }
            //走到这如果j的大小等于模式串长度，说明找到了解
            if (j == chars2.length) {
                return i - j;
            }
        }
        return -1;//没找到
    }

    //lps数组
    static int[] lps(char[] pattern) {//lps数组的创建以模式串为主
        int[] lps = new int[pattern.length];//lps数组,长度为模式串
        int i = 1;//左指针
        int j = 0;//右指针
        while (i < pattern.length) {
            if (pattern[i] == pattern[j]) {
                //找到了相同字符
                lps[i] = j + 1;//更新lps数组
                i++;
                j++;
            } else if (j == 0) {
                i++;
            } else {
                j = lps[j - 1];//将j更新lps数组中j-1索引处的值
            }
        }
        return lps;
    }

    public static void main(String[] args) {
        System.out.println(new Kmp().strStr("sadbutsad", "sad"));
        System.out.println(new Kmp().strStr("abcabcabd", "abcabd"));
    }
}
