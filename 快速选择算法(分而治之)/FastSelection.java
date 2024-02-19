/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-19
 * Time: 16:23
 */
/*
 * 快速选择排序问题简述：给你一个整形数组 7 9 1 3 4，找到数组中第i个大的数字
 * =============================================================================
 * 老方法：先使用Arrays.sort()方法对数组进行排序，然后返回第i个元素
 * ---缺点：时间复杂度为：n*O(logn);
 *  =============================================================================
 * 新方法 - 采用分而治之的思想，将大问题转换为多个小问题进行解决
 * ---优点：时间复杂度为：O(n);
 * 步骤：
 * ---1.首先，调用partition()方法，将数组进行分区，并返回最终的基准点的下标，交换规则：基准点左边都比基准点小，右边都比基准点大
 * ---2.然后开始判断返回的基准点下标和给定的第i个数字的大小
 * ---如果基准点下标和给定的数字i相等，那么数组中第i个大的数字就是基准点
 * ---如果基准点下标比给定的数字i小，那么向基准点右边的区域继续递归寻找
 * ---如果基准点下标比给定的数字i大，那么向基准点左边的区域继续递归寻找
 * ================================================================================================
 * */
public class FastSelection {
    public static int quickSort(int[] array, int left, int right, int k) {
        //根据给定的数组，求出一个基准点，并执行交换规则
        int p = partition(array, left, right);
        //开始判断基准点的位置和k的大小
        if (p == k) {
            return array[p];
        } else if (p > k) {
            return quickSort(array, left, p - 1, k);
        } else {
            return quickSort(array, p + 1, right, k);
        }
    }

    private static int partition(int[] array, int left, int right) {
        int pv = array[right];//选择最右边的元素作为基准点元素
        int i = left;//i指向左边界
        int j = left;//j也指向左边界
        while (j < right) {//j走向数组尾部终止
            if (array[j] < pv) {//如果j小于基准点，则交换j与i的位置
                swap(array, i, j);//交换
                i++;//只有当j小于基准点的时候，才往后走
            }
            j++;//j每部都走
        }
        //交换基准点与i的位置
        swap(array, i, right);
        return i;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println(quickSort(new int[]{3, 2, 1, 5, 6, 4}, 0, 5, 2));
    }
}
