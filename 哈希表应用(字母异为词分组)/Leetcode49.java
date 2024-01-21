import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 18:59
 */
/*
leetcode49
给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。

字母异位词 是由重新排列源单词的所有字母得到的一个新单词。



示例 1:

输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
示例 2:

输入: strs = [""]
输出: [[""]]
示例 3:

输入: strs = ["a"]
输出: [["a"]]
* */
public class Leetcode49 {
    /*
     * 解题思路：
     * ---什么是字母异为词？就是组成单词的字母都是相同的，就是顺序不同，那么我们可以根据这个原理
     * ---将按顺序排列后的单词，相同的分一组即可
     * ---过程：
     * ---1.创建一个哈希表，key存储的是排序后的单词，value存的是排序后单词与key值相同的那些单词
     * ---2.遍历给定的字符串数组，将每个字符串先转换为字符数组，排序后，再转换为字符串，并根据排序后的字符串
     * ---3.获取哈希表中的value(分组集合)，如果哈希表中此key的value为null，那么就创建一个新的集合，并将该字符串放入集合中
     * ---4.如果，哈希表中存在此key的value，那么就直接将该字符串加入此集合中
     * ===========================================================================================
     * */
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();//哈希表
        for (String str : strs) {//遍历给定的字符串数组
            char[] chars = str.toCharArray();//字符串转字符数组
            Arrays.sort(chars);//排序
            String key = new String(chars);//排序后转字符串
            //如果list为null，那么自动创建集合，并将此key放入哈希表中
            /*
            * 此方法作用：当map集合中的此key对应的value不存在的时候，那么会自动创建
            * ---一个空的list集合，并将key和value加入哈希表中(就是调用 map.put(key,new ArrayList<>()))
            ======================================================================================
            * */
            List<String> list = map.computeIfAbsent(key, k -> new ArrayList<>());
            //将该字符串放入对应的key的分组
            list.add(str);
        }
        return new ArrayList<>(map.values());
    }
}
