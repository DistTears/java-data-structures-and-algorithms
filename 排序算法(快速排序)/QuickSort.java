import java.util.Arrays;
import java.util.Random;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-23
 * Time: 11:39
 */
public class QuickSort {
    public static void main(String[] args) {
        //创建一个打乱顺序的数组容器
        int[] array = new int[10];
        //随机给数字
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }
        System.out.println("排序前的顺序是->" + Arrays.toString(array));
        //调用快速排序的方法 - 三个参数是 1.数组 2.开始索引 3.结束索引
        fastSearch(array, 0, array.length - 1);
        System.out.println("排列后的顺序是->" + Arrays.toString(array));
    }

    /*
     * 方法作用：递归实现快速排序
     * =======================================================================================
     * */
    private static void fastSearch(int[] array, int i, int j) {
        //先定义两个指针,作为开始索引和结束索引的指向
        int start = i;
        int end = j;
        //递归停止的条件
        if (start > end) {
            return;
        }
        //记录基准数
        int basicNumber = array[i];
        //理由循环找到要交换的数字
        while (start != end) {
            //先利用end指针从后往前找,找到比基准数要小的数字
            while (true) {
                if (end <= start || basicNumber > array[end]) {
                    break;
                }

                end--;
            }
            //等end找到比基准数还要小的数字,start再开始向后找,比基准数要大的数字
            while (true) {
                if (end <= start || basicNumber < array[start]) {
                    break;
                }
                start++;
            }
            //两边都找到了对应的数组就开始交换数据,达成基准数左边的数都比基准数小,右边的数字都比基准数大
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
        }
        //达成基准数左边的数都比基准数小,右边的数字都比基准数大,后start==end后,该位置就是基准数的位置,
        // 把该位置和基准数交换位置
        int temp = array[i];
        array[i] = array[start];
        array[start] = temp;
        //然后再利用递归思想,把原基准数左边的数据和基准数右边的数据都排列
        fastSearch(array, i, start - 1);
        fastSearch(array, start + 1, array.length - 1);
    }
}
