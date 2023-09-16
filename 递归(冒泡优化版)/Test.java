import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-16
 * Time: 16:56
 */
/*
 * 递归 - 冒泡排序优化版
 * =========================================
 * 为什么要对冒泡排序进行优化？
 * ---因为如果遇到只需要交换一次就可以完成排序的情况，那么递归不会中断，依然会继续进行，浪费时间
 * ================================================================================
 * 优化的思想？
 * ---每当i 和 i+1元素进行交换的时候，记录下此时i的位置，因为如果一轮结束下来，i还是这个位置，那么说明此时i
 * ---作为边界，i右边的都是有序的，i左边的不是有序的，只需要再排序包括x在内的左边的元素即可。
 * */
public class Test {
    /*
     * 此方法用于调用递归的冒泡排序,只需要输入要排序的数组即可,不再需要输入递归的右边界
     * */
    public static void bubbleSort(int[] arr) {
        bubble(arr, arr.length - 1);
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    /*
     * 递归 - 冒泡排序算法的实现
     * 参数1：要排序的数组
     * 参数2：要排序范围的右边界
     * return :void
     * */
    public static void bubble(int[] array, int right) {
        //递归终止的条件,范围内没有元素再需要排列
        if (right == 0) {
            return;
        }
        int x = 0;//用于记录当交换元素是i的位置
        for (int i = 0; i < right; i++) {
            //如果前一个元素比后一个元素大，就交换位置
            if (array[i] > array[i + 1]) {
                 x = i;//记录i的位置
                int temp = array[i];
                array[i] = array[i + 1];
                array[i + 1] = temp;
            }
        }
        //将从头到x位置的元素进行排序即可
        bubble(array, x);
    }
}

