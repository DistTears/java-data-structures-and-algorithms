import com.sun.jdi.ThreadReference;

import java.util.TreeSet;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-29
 * Time: 17:54
 */
/*
 * 有重复元素的全排列问题 - (基于无重复元素的全排列问题，我们只需要使用set集合去存储排列好的元素即可)
 * */
public class Main {
    //开始递归演练
    public static void allSort(char[] chars, int head, TreeSet<String> set) {
        if (head >= chars.length - 1) {
            set.add(new String(chars));/*
            //递归退出的条件就是当head指向指向数组中最后一个元素的时候，
            无需再进行全排列，因为此时这种情况已经排列完毕
                                                         */
        } else {
            for (int i = head; i < chars.length; i++) {
                swap(chars, i, head);//将每个元素都逐一作为数组的位置0
                allSort(chars, head + 1, set);//将后面的数组进行全排列
                swap(chars, i, head);//将开始交换的元素，进行还原，以便于进行下一种情况的排列
            }
        }
    }

    //交换位置方法
    public static void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }

    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        allSort(new char[]{'1', '2', '3', '4',}, 0, set);
        for (String s : set) {
            System.out.println(s);
        }
    }
}
