/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 19:40
 */
/*
 * 关于归并排序：
 * 1.最好的情况：O(nlog(n))
 * 2.最坏的情况：O(nlog(n))
 * 3.平均的情况：O(nlog(n))
 * 4.空间复杂度：O(n)
 * 5.稳定性：稳定
 * 6.思想：分而治之
  ================================================================================
 * 实现归并排序的核心思想要点：
 * 1.分 - 每次从中间切一刀，处理的数据减少一半
 * 2.治 - 当数据仅仅只剩下一个的时候，可以认为有序
 * 3.合 - 两个有序的结果，可以进行合并
 * ==============================================================================
 * */
public class MergeSort {
    /*
     * 方法作用：合并两个有序数组进新的数组中
     * =========================================================================================
     * */
    private static void mergeNew(int[] nums1, int i, int j, int[] nums2, int n, int m, int[] nums3, int k) {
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

    /*
     * 方法作用：利用归并排序，将数组按照从小到大的顺序进行排列
     * 参数1：要排序的数组
     * ===========================================================================================
     * */
    public static void mergeSort(int[] nums) {
        sort(nums, 0, nums.length - 1, new int[nums.length]);
    }

    /*
     * 方法作用：递归实现归并排序
     * 参数1：要排序的数组
     * 参数2：数组排序有效范围的左范围
     * 参数3：数组排序有效范围的右范围
     * 参数4：传入一个新数组，并于合并多个数组
     * return：无
     * =============================================================================================
     * */
    public static void sort(int[] nums, int left, int right, int[] temp) {
        //治，当数组内有效排序的数据只有一个的时候，认为有序，无序排序，也是递归的退出条件
        if (left == right) {

            return;
        }
        //1.分，将整个数组一分为2，数据减半
        int mid = (left + right) >>> 1;
        //3.合，开始合并数据，将有序的数据进行合并
        sort(nums, left, mid, temp);
        sort(nums, mid + 1, right, temp);
        //4.执行最后的合并
        mergeNew(nums, left, mid, nums, mid + 1, right, temp, left);//这里要从left开始合并
        //最后，将排序后新数组中的数组，拷贝进原数组中即可
        System.arraycopy(temp, left, nums, left, right - left + 1);
    }

    /*
     * 方法作用：非递归(自低向上)的实现归并排序
     * =============================================================================================
     * */
    public static void mergeSort2(int[] nums) {
        int n = nums.length;
        int[] a2 = new int[n];
        //width代表有序区间的宽度，取值一次为1，2，4
        for (int width = 1; width < n; width = width << 1) {
            //[left,right] 分别代表合并区间的左右边界
            for (int left = 0; left < n; left += 2 * width) {
                int right = Math.min(left + 2 * width - 1, n - 1);
                int m = Math.min(left + width - 1, n - 1);
                mergeNew(nums, left, m, nums, m + 1, right, a2, left);

            }
            System.arraycopy(a2, 0, nums, 0, n);
        }
    }
}
