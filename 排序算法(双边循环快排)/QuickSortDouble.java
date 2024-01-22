/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 21:39
 */
/*
 * 双边循环快排：
 * =========================================================================
 * 双边循环快排的核心思想：
 * 1.选择最左侧元素作为基准点
 * 2.j找比基准点小的，i找比基准点大的，一旦找到，二者进行交换
 * ---j从右向左
 * ---i从左向右
 * 3.最后基准点与i交换，i积为基准点的最终索引
 * ==========================================================================
 * */
public class QuickSortDouble {
    /*
     * 方法作用：根据双边循环快排对数组进行升序排列
     * 方法实现：通过调用递归方法实现
     * =======================================================================
     * */
    public static void quickSort(int[] array) {
        quicksortLomuto(array, 0, array.length - 1);
    }

    /*
     * 方法作用：递归实现单边循环快速排序
     * 参数1：要排序的数组
     * 参数2：要排序的左范围
     * 参数3：要排序的右范围
     * return：无
     * 方法实现：先找到基准点，找到基准点后说明，基准点左边都比自己小，右边都比自己大
     * ---然后，在递归，将基准点左边进行排序，右边进行排序
     * =============================================================================
     * */
    private static void quicksortLomuto(int[] array, int left, int right) {
        if (left >= right) {//如果left>=right了，递归中断
            //说明此时数组只有一个元素，无需再排序
            //直接返回
            return;
        }
        int pv = partition(array, left, right);//抽取基准点
        quicksortLomuto(array, 0, pv - 1);//
        quicksortLomuto(array, pv + 1, right);
    }

    /*
     * 方法作用：找到基准点，实现数组分区，并满足基准点左边都比自己小，右边都比自己大
     * 参数1：数组
     * 参数2：左范围
     * 参数3：右范围
     * return：基准点的索引
     * 方法实现：
     *  * 1.选择最左侧元素作为基准点
     * 2.j找比基准点小的，i找比基准点大的，一旦找到，二者进行交换
     * ---j从右向左
     * ---i从左向右
     * 3.最后基准点与i交换，i积为基准点的最终索引
     * =============================================================================
     * */
    private static int partition(int[] array, int left, int right) {
        int pv = array[left];//以最左边的元素为基准点
        int i = left;//i指向左边界
        int j = right;//j指向右边界
        while (i < j) {
            while (i < j && array[j] > pv) {
                j--;
            }
            while (i < j && array[i] <= pv) {
                i++;
            }
            //走到这里说明，i找到了比基准点大的元素，j找到了比基准点小的元素，交换位置
            swap(array, i, j);
        }
        //最后归位基准点的位置
        swap(array, i, left);
        return i;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
