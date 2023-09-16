import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-16
 * Time: 17:17
 */
/*
 * 递归 - 插入查找算法
 * ============================================
 * 插入查找的算法思想：以数组的第一个元素作为有序序列，把后面的所有元素作为无序序列，让无序序列的元素一个一个向有序序列去找
 * ---插入位置，如果遇到大的值，那么让大的值向后移动一位，如果遇到小的，那么说明这个小元素的后面位置就是要插入的位置
 * ---最后当无序序列遍历到尾部的时候，排序结束，
 * ---注意：另外在向左找插入位置的时候要注意边界问题
 * =============================================================================
 * 优化的点：如果2 4 3,2是有序序列，4 3是无序序列，那么2刚好比4要小，我们可以给出判断如果i+1 ！=low,
 * ---再去进行arr[i+1] = temp,这样会省略一次赋值操作，更节省时间空间
 * */
public class Test {
    public static void main(String[] args) {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        insertSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    /*
     * 更方便的调用递归方法的方法
     * */
    public static void insertSort(int[] arr) {
        insert(arr, 1);
    }

    /*
     * 插入排序的递归方法
     * 参数1：要排序的数组
     * 参数2：无序序列的头索引
     * return:void
     * */
    private static void insert(int[] arr, int low) {
        //递归终止的条件就是low无序序列的头部指向数组的长度
        if (low == arr.length) {
            return;
        }
        //开始实现内部逻辑 - 记录无序序列头元素的值，并向有序序列中找到插入的位置
        int temp = arr[low];//记录元素
        int i = low - 1;//有序序列的尾部
        while (i >= 0 && arr[i] > temp) {//这里要注意i的边界问题
            //去找到那个更小的元素
            //如果比temp大，那么就向后移动一个位置
            arr[i + 1] = arr[i];
            i--;
        }
        //把该元素插入i后面的位置
        if (i + 1 != low) {
            arr[i + 1] = temp;//优化
        }
        //然后无序序列的左边界移动一位，再排序
        insert(arr, ++low);
    }
}
