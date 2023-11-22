import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-04
 * Time: 18:21
 */

public class Test {
    /*
     * 方法作用：合并两个有序数组(将nums2数组合并到nums1数组中，并按照升序排列)
     * 参数1：一号数组
     * 参数2：一号数组有效元素的长度
     * 参数3：二号数组
     * 参数4：二号数有效元素的长度
     * return:无
     * 方法实现：创建一个新的数组，并使用递归函数将两个数组合并到新的数组中
     * */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] nums3 = new int[nums1.length];//新数组的长度应该是nums1数组的长度
        mergeNew(nums1, 0, m - 1, nums2, 0, n - 1, nums3, 0);
        //将nums3拷贝到nums1
        System.arraycopy(nums3, 0, nums1, 0, nums1.length);
        System.out.println(Arrays.toString(nums1));
    }

    /*
     * 方法作用：递归合并nums1数组和nums2数组，到nums3数组中
     * 参数1：一号数组
     * 参数2：一号数组的起始索引
     * 参数3：一号数组的结束索引
     * 参数4：二号数组
     * 参数5：二号数组的起始索引
     * 参数6：二号数组的结束索引
     * 参数7：要合并进的新数组
     * 参数8：新数组的索引
     * */
    private void mergeNew(int[] nums1, int i, int j, int[] nums2, int n, int m, int[] nums3, int k) {
        if (j < i) {//如果nums1中剩余比较的元素为空，那么就把nums2中的剩余元素拷贝进新数组中
            System.arraycopy(nums2, n, nums3, k, m - n + 1);
            return;
        }
        if (m < n) {//如果nums2中剩余比较的元素为空，那么就把nums1中的剩余元素拷贝进新数组中
            System.arraycopy(nums1, i, nums3, k, j - i + 1);
            return;
        }
        if (nums1[i] < nums2[n]) {//如果nums1[i]的元素比nums2[n]的元素小，那么就把nums1[1]元素放入nums3，同时更新
            //---i和k
            nums3[k] = nums1[i];
            mergeNew(nums1, i + 1, j, nums2, n, m, nums3, k + 1);
        } else {//如果nums1[i]的元素比nums2[n]的元素大，那么就把nums2[n]元素放入nums3，同时更新n和k
            nums3[k] = nums2[n];
            mergeNew(nums1, i, j, nums2, n + 1, m, nums3, k + 1);
        }
    }

    public static void main(String[] args) {
        new Test().merge(new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3);
    }
}
