import java.util.HashSet;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-27
 * Time: 13:29
 */
public class Main {
    public static void main(String[] args) {
        char[] strs = new char[]{'1', '2', '3'};//要全排列的值的数组
        HashSet<String> set = new HashSet<>();//用于存放全排列后的字符串

        /*
         *  //全排列的递归的方法
         * 参数1：要进行全排列的值的数组
         * 参数2：要排列的起始索引
         * 参数3：要排列的终止索引
         * 参数4：把排列好的字符串存放进的set集合
         * */
        fun(strs, 0, strs.length - 1, set);
        System.out.println(set);
    }

    private static void fun(char[] strs, int from, int to, HashSet<String> set) {
        //递归终止的条件 - 当from==to的时候，说明只指向一个元素不用交换，
        //此时，元素也已经进行排列好了，可以直接返回
        if (from == to) {
            set.add(new String(strs));
        } else {
            //否则，就循环交换from到to之间的元素
            for (int i = from; i <= to; i++) {
                swap(strs, i, from);
                fun(strs, from + 1, to, set);
                swap(strs, i, from);
            }
        }
    }
    private static void swap(char[] strs, int i, int from) {
        char c = strs[i];
        strs[i] = strs[from];
        strs[from] = c;
    }

}
