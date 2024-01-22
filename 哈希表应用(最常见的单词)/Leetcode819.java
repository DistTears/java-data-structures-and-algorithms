import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 21:42
 */
/*
leetcode819
给你一个字符串 paragraph 和一个表示禁用词的字符串数组 banned ，返回出现频率最高的非禁用词。题目数据 保证 至少存在一个非禁用词，且答案 唯一 。

paragraph 中的单词 不区分大小写 ，答案应以 小写 形式返回。



示例 1：

输入：paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.", banned = ["hit"]
输出："ball"
解释：
"hit" 出现了 3 次，但它是禁用词。
"ball" 出现了两次（没有其他单词出现这么多次），因此它是段落中出现频率最高的非禁用词。
请注意，段落中的单词不区分大小写，
标点符号会被忽略（即使它们紧挨着单词，如 "ball,"），
并且尽管 "hit" 出现的次数更多，但它不能作为答案，因为它是禁用词。
示例 2：

输入：paragraph = "a.", banned = []
输出："a"
* */
public class Leetcode819 {
    /*
     * 解题思路：
     * ---1.首先，我们需要根据正则表达式(非单词)，将整个语句分成一个一个的单词，然后进行操作
     * ---2.创建哈希表，将每个单词作为key，单词出现的次数作为value
     * ---3.将给定的数组转换为哈希表，并每次循环遍历所有单词，判断如果该单词存在哈希表中，那么不放入上述创建的哈希表
     * ---4.最后，找出哈希表中value最大的那个键值对，并将其key返回即可
     * ============================================================================================
     * */
    public String mostCommonWord(String paragraph, String[] banned) {
        String[] splits = paragraph.toLowerCase().split("\\W");//将语句分割成单词组
        HashMap<String, Integer> map = new HashMap<>();//创建哈希表
        Set<String> set = Set.of(banned);//将数组转换为哈希表
        for (String key : splits) {//循环遍历单词组
            if (!set.contains(key)) {//满足条件才能加入哈希表中
                map.compute(key, (k, v) -> v == null ? 1 : v + 1);//如果
                //哈希表中的key对应的value为null，那么就创建并初始化为1，否则就是vale+1
            }
        }
        //走到这说明，单词的次数已经全部初始化完毕，开始提取value最大的那个键值对
        Optional<Map.Entry<String, Integer>> optional = map.entrySet().stream().max(Map.Entry.comparingByValue());
        //最后，返回此键值对的key，如果不存在，那么返回null
        return optional.map(Map.Entry::getKey).orElse(null);
    }

    public static void main(String[] args) {
        Leetcode819 leetcode819  = new Leetcode819();
        System.out.println(leetcode819.mostCommonWord("Bob hit a ball, the hit BALL flew far after it",new String[]{"hit"}));
    }
}
