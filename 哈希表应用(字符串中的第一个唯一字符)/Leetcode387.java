/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 21:26
 */
/*
leetcode387
给定一个字符串 s ，找到 它的第一个不重复的字符，并返回它的索引 。如果不存在，则返回 -1 。



示例 1：

输入: s = "leetcode"
输出: 0
示例 2:

输入: s = "loveleetcode"
输出: 2
示例 3:

输入: s = "aabb"
输出: -1
* */
public class Leetcode387 {
    /*
     * 解题思路：如果可以用HashMap且不需要value的问题，都转用数组解决更有效率
     * ---核心思想：两次遍历数组，第一次遍历字符数组，将每个元素出现的次数都保存到一个大小为26的数组中
     * ---第二次遍历数组，遍历字符数组，判断该元素出现的次数是否是1，
     * ---最后，将第一个出现次数为1的元素的索引返回即可
     * */
    public int firstUniqChar(String s) {
        int[] array = new int[26];//次数数组
        char[] chars = s.toCharArray();
        for (char c : chars) {//第一次遍历数组
            array[c - 97]++;
        }
        for (int i = 0; i < chars.length; i++) {//第二次遍历数组
            char c = chars[i];
            if (array[c - 97] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Leetcode387 l = new Leetcode387();
        System.out.println(l.firstUniqChar("leetcode"));
    }
}

