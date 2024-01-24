/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-24
 * Time: 17:17
 */
/*
* leetcode1122
给你两个数组，arr1 和 arr2，arr2 中的元素各不相同，arr2 中的每个元素都出现在 arr1 中。

对 arr1 中的元素进行排序，使 arr1 中项的相对顺序和 arr2 中的相对顺序相同。未在 arr2 中出现过的元素需要按照升序放在 arr1 的末尾。



示例 1：

输入：arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
输出：[2,2,2,1,4,3,3,9,6,7,19]
示例  2:

输入：arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
输出：[22,28,8,6,17,44]
* */

public class Leetcode1122 {
    /*
     * 解题思路 - 使用计数排序的思想
     * 核心思想：
     * 1.首先，遍历要排序的数组，将要排序的数组里面所有的元素出现的总次数根据元素本身当作索引，放入count数组中
     * 2.然后，创建一个新的数组，作为排序后的数组
     * 3.遍历给定的顺序数组，按照给定的顺序数组里的元素本身当作索引，从count数组中取出元素，放入排序后的数组中
     * 4.最后，再遍历count数组，将要排序的数组中顺序数组没有的元素，按照顺序放入新的数组后面
     * 5.最后返回新的数组即可
     * ==========================================================================================
     * */
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];//创建次数数组
        for (int i = 0; i < arr1.length; i++) {//循环遍历要排序的数组，将元素出现的次数放入count数组中
            count[arr1[i]]++;
        }
        int[] results = new int[arr1.length];//新数组，排序后最终的数组
        //遍历给定的顺序数组arr2，按照arr2的顺序从count数组中依次提取元素，放入新数组中
        int k = 0;
        for (int i : arr2) {
            //将arr1中的元素，按照arr2中出现的元素顺序，将其放入新的数组中
            while (count[i] > 0) {
                results[k++] = i;
                count[i]--;
            }
        }
        for (int i = 0; i < count.length; i++) {
            //最后再遍历一遍count数组，将arr2中没出现的元素，按照顺序放入新数组中
            while (count[i] > 0) {
                results[k++] = i;
                count[i]--;
            }
        }
        return results;
    }
}
