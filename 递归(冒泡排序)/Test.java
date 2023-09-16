import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-16
 * Time: 16:39
 */
/*
 * 递归 - 冒泡排序的实现
 * =============================================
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
        for (int i = 0; i < right; i++) {
            //如果前一个元素比后一个元素大，就交换位置
            if (array[i] > array[i + 1]) {
                int temp = array[i];
                array[i] = array[i + 1];
                array[i + 1] = temp;
            }
        }
        //冒泡排序每次都会把范围内最大的那个数排号，所以下一次要排序的右边界就是源右边界-1
        bubble(array, right - 1);
    }
}
