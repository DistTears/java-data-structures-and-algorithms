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
        int[] nums3 = new int[nums1.length];//合并nums1和nums2两个数组的新数组
        int i = 0;//nums1数组的索引
        int j = 0;//nums2数组的索引
        int k = 0;//nums3数组的索引
        while (i < m && j < n) {
            if (nums1[i] < nums2[j]) {
                nums3[k] = nums1[i];
                i++;
            } else {
                nums3[k] = nums2[j];
                j++;
            }
            k++;
        }
        if (i >= m) {
            System.arraycopy(nums2, j, nums3, k, n - j);
        }
        if (j >= n) {
            System.arraycopy(nums1, i, nums3, k, m - i);
        }
        System.arraycopy(nums3, 0, nums1, 0, nums1.length);
        System.out.println(Arrays.toString(nums1));
    }


    public static void main(String[] args) {
        new Test().merge(new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3);
    }
}
