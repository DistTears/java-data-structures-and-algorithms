/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 21:12
 */
/*
 * 单边循环快排(lomuto洛穆托分区方案)：
 * ==============================================================
 * 单边循环快排的核心思想：每轮找到一个基准点元素，把比它小的放到它左边，比它大的放到它
 * ---右边，这成称为分区
 * 1.选择最右边的元素作为基准点元素
 * 2.j指针负责找到比基准点小的元素，一旦找到则与i进行交换
 * 3.i指针指向大于基准点的左边界，也是每次交换的目标索引
 * 4.最后基准点与i交换，i即为分区位置
 * =====================================================================
 * */
public class QuickSortLomuto {
    /*
     * 方法作用：根据单边循环快排对数组进行升序排列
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
     *  * 1.选择最右边的元素作为基准点元素
     * 2.j指针负责找到比基准点小的元素，一旦找到则与i进行交换
     * 3.i指针指向大于基准点的左边界，也是每次交换的目标索引
     * 4.最后基准点与i交换，i即为分区位置
     * =============================================================================
     * */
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
}
