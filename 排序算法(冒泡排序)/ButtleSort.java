import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 17:01
 */
/*
 * 递归 - 冒泡排序优化版
 * ================================================================================
 * 为什么要对冒泡排序进行优化？
 * ---因为如果遇到只需要交换一次就可以完成排序的情况，那么递归不会中断，依然会继续进行，浪费时间
 * ================================================================================
 * 优化的思想？
 * ---每当i 和 i+1元素进行交换的时候，记录下此时i的位置，因为如果一轮结束下来，i还是这个位置，那么说明此时i
 * ---作为边界，i右边的都是有序的，i左边的不是有序的，只需要再排序包括x在内的左边的元素即可。
 * ================================================================================
 * */
public class ButtleSort {
    /*
     * 此方法用于调用递归的冒泡排序,只需要输入要排序的数组即可,不再需要输入递归的右边界
     * */
    public static void bubbleSort(int[] arr) {
        bubble(arr, arr.length - 1);
    }


    /*
     * 递归 - 冒泡排序算法的实现
     * 参数1：要排序的数组
     * 参数2：要排序范围的右边界
     * return :void
     * ========================================================================================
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

    /*
     * 方法作用：非递归实现冒泡排序
     * 参数：要排序的数组
     * return：无
     * 方法实现：n个元素的数组需要排序的总次数是n-1(每次只需要把最大的那个元素进行排序)
     * ---然后，从数组开头到为排序的数组结尾开始遍历，前面的数字大于后面的数字就交换位置，
     * ---这样，每遍历一次，最大的那个数字就排好序了，所以只需要遍历n-1次即可
     * ==================================================================================
     * */
    public static void buttleSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {//总次数为n-1
            for (int j = 0; j < array.length - i - 1; j++) {//比较的长度是从数组开头直到未排序的数组结尾
                if (array[j + 1] < array[j]) {
                    int temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;

                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        //bubbleSort(arr);
        buttleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
