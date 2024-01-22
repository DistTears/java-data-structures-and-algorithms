/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 20:45
 */
/*
 * 实现JAVA底层：Arrays.sort()方法所使用的归并插入结合排序算法
 * ============================================================================
 * 归并插入算法的实现：
 * ---当要排序的元素小于32的时候，使用插入排序效率会更高，
 * ---当元素大于32的时候，使用归并排序，效率会更高
 * ============================================================================
 * */
public class MergeInsertion {
    /*
     * 插入排序的递归方法
     * 参数1：要排序的数组
     * 参数2：无序序列的头索引
     * return:void
     * ============================================================================
     * */
    private static void insert(int[] arr, int left, int right) {
        for (int low = left + 1; low <= right; low++) {
            int t = arr[low];
            int i = low - 1;
            while (i >= left && t < arr[i]) {
                arr[i + 1] = arr[i];
                i--;
            }
            if (i != low - 1) {
                arr[i + 1] = t;
            }
        }
    }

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
        if (right - left <= 32) {
            insert(nums, left, right);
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
}
