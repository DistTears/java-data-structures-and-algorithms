import java.util.ArrayList;
import java.util.Collections;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-23
 * Time: 18:21
 */
/*
 * 关于桶排序：
 * 1.最好的情况：O(n)
 * 2.最坏的情况：O(n^2)
 * 3.平均的时间复杂度：O(n+k)
 * 4.空间复杂度：O(n+k)
 * 5.稳定性：稳定
 * 6.思想：分治
 * ==========================================================================================
 * 桶排序的核心思想及其过程： - 将整个数组中的数据分为几大桶，然后分别对每桶元素进行处理，最后进行合并，增加效率
 * 1.首先，我们要先找到数组中的最大元素max和最小元素min，并创建一个大小为max-min+1的新数组，各个索引为一个桶
 * 2.然后，我们遍历给定的数组，把每个元素按照(元素-min)索引位置，放入元素
 * 3.接着，我们遍历新数组，将里面每一个桶内部的元素都进行一个排序，并把排序后的元素重新放入给定的数组
 * 4.最后，完成桶排序
 * ---以上的方法是以空间换时间，时间效率会很高
 * ==============================================================================================
 * */
public class BucketSort {
    /*
     * 方法作用：空间换时间实现桶排序
     * ============================================================================================
     * */
    public static void bucketSort1(int[] arr) {
        int max = arr[0];//数组中最大的那个元素
        int min = arr[0];//数组中最小的那个元素
        for (int i : arr) {
            if (i > max) {
                max = i;//更新最大元素
            }
            if (i < min) {
                min = i;//更新最小元素
            }
        }
        ArrayList<Integer>[] lists = new ArrayList[max - min + 1];//创建桶
        for (int i : arr) {
            lists[i - min] = new ArrayList<>();//创建桶
            lists[i - min].add(i);//将元素放入桶
        }
        int k = 0;
        for (ArrayList<Integer> list : lists) {
            if (list != null) {
                //对每个桶进行排序
                Collections.sort(list);
                for (Integer i : list) {
                    arr[k++] = i;//将排序后的元素放入原来的数组
                }
            }

        }
    }
}
