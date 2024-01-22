import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 17:23
 */
/*
 * 关于选择排序：
 * 1.最好的情况：O(n^2)
 * 2.最坏的情况：O(n^2)
 * 3.平均的情况：O(n^2)
 * 4.空间复杂度：O(1)
 * 5.稳定性：不稳定
 * 6.思想：比较
 * =====================================================================================
 * 选择排序的过程：
 * ---1.从数组的头部或者尾部开始，将任意一方作为最大的(最小的)元素max(min)，然后，从数组的另一端
 * ---2.开始遍历，如果遍历到的元素比max(min)还大(小)，则将max(min)的值替换为遍历到的元素(交换位置)
 * ---3.最后，遍历n-1次即可
 * =======================================================================================
 * 优化思路：如果本身就是数组中最小(最大的)那个，那么不需要再进行交换，提高效率
 * ========================================================================================
 * */
public class SelectionSort {
    /*
     * 方法作用：选择排序
     * 参数：要排序的数组
     * return：无
     * ===============================================================================
     * */
    public static void selectionSort(int[] arr) {
        for (int left = 0; left < arr.length - 1; left++) {//从最左边开始，升序排列
            int min = left;
            for (int right = left + 1; right < arr.length; right++) {
                if (arr[right] < arr[min]) {//如果右边的元素比最小的还小，则将最小的下标替换为右边的下标
                    min = right;
                }
            }
            //优化思想，如果本身就是最小的，那么不需要交换
            if (!(min == left)) {
                swap(arr, left, min);
            }
        }
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 2, 4};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
