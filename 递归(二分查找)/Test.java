/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-16
 * Time: 16:18
 */
/*
 * 递归算法 - 写二分查找
 * ======================================================
 * */
public class Test {

    public static void main(String[] args) {
        System.out.println(binchSearch(new int[]{1, 2, 3, 4, 5}, 3, 0, 4));
        System.out.println(binchSearch(new int[]{1, 2, 3, 4, 5}, 0, 0, 4));
    }

    /*
     * 递归的方法 - 二分查找
     * 参数1：要查找的数组
     * 参数2：要查找的元素
     * 参数3：所要搜索范围的左边界
     * 参数4：所要搜索范围的右边界
     * return: 要查找元素在数组中的索引
     * */
    public static int binchSearch(int[] arr, int target, int left, int right) {
        //递归终止的条件，左指针 超过右指针
        if (left > right) {
            return -1;
        }
        int mid = (left + right) >>> 1;//求中间索引
        if (arr[mid] > target) {
            //中间的值大于要找的值,要左边的范围
            return binchSearch(arr, target, left, mid - 1);
        } else if (arr[mid] < target) {
            //中间的值小于要找的值，要右边的索引
            return binchSearch(arr, target, mid + 1, right);
        } else {
            //找到了
            return mid;
        }
    }
}
