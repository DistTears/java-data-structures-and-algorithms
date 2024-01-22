import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-06
 * Time: 18:52
 */
/*
 *
 * 关于堆排序：
 * =======================================================================
 * 1.最好的情况：O(nlogn)
 * 2.最坏的情况：O(nlogn)
 * 3.平均的时间复杂度：O(nlogn)
 * 4.空间复杂度：O(1)
 * 5.稳定性：不稳定
 * 6.思想：选择
 * =======================================================================
 * 堆排序的实现 -
 * =======================================================================
 * 实现堆排序的重要三步：
 * 1.首先，将给定的数组建立大顶堆的情况，数组0索引的位置一定是最大的元素
 * 2.然后，将堆顶和堆尾的元素进行交换
 * 3.然后，调用堆的下潜方法down()，将堆顶的元素恢复到大顶堆的思想
 * 4.最后，每交换一次元素，size元素就-1，当size元素还剩最后一个的时候，说明堆排序已经完毕
 * ---所以，循环的条件就是size>1
 * =============================================================================
 * */
@SuppressWarnings("all")
public class HeapSort {
    private int[] array;//堆的底层数组
    private int size;//堆中有效元素的个数

    /*
     * 构造方法将给定的数组执行建堆操作-大顶堆
     * */
    public HeapSort(int[] array) {
        this.array = array;
        this.size = array.length;
        heapify();
    }

    /*
     * 建堆
     * */
    private void heapify() {
        int last = (size / 2) - 1;//最后一个非叶子节点
        for (int i = last; i >= 0; i--) {
            down(i);//执行下潜操作
        }
    }

    /*
     * 下潜操作 - 大顶堆
     * */
    private void down(int parent) {
        int left = parent * 2 + 1;
        int right = left + 1;
        int max = parent;
        if (left < size && array[left] > array[max]) {
            max = left;
        }
        if (right < size && array[right] > array[max]) {
            max = right;
        }
        if (max != parent) {
            swap(parent, max);
            down(max);
        }
    }

    /*
     * 交换数组中两个索引的位置
     * */
    private void swap(int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    /*
     * ====================================================================================
     * 方法作用：堆排序 - 将堆中的数组按照从小到大的数据排列
     * 参数：无
     * return：无
     * 方法实现：将原有的大顶堆按照从小到大的顺序进行排列一共分为三步：
     * 1.将堆中首部和尾部的元素进行交换
     * 2.然后，将首部的元素执行下潜操作，让其恢复至大顶堆
     * 3.最后，循环终止的条件就是，当size为1的时候，说明还剩下一个元素，无需再次交换，排列完毕
     * ---要注意的是：这里一定更改的是size的值，因为down()下潜方法里的判断条件是和size有关的，
     * ---所以，修改的一定要是size不能是其他的变量
     * */
    public void sort() {
        while (size > 1) {
            swap(0, size - 1);
            size--;
            down(0);

        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = -1; i <= array.length; i++) {
            if (i == -1) {
                sb.append("[");
            } else if (i == array.length) {
                sb.append("]");
            } else {
                sb.append(array[i] + " ");
            }
        }
        return sb.toString();
    }
}
