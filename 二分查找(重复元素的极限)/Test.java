/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-02
 * Time: 21:46
 */
/*
 * 该版本的二分查找算法,讨论的是当数组中出现重复元素的时候,二分查找会如何处理,
 * 并且找出重复元素最左边或者最右边的元素的索引
 * ===================================================================
 * 问题1:当数组中出现重复元素的时候,二分查找是如何处理的?
 * ---解答:当第一次查找到该元素的时候,就会返回此时元素的索引,而不会继续往后寻找其余重复元素
 * */
public class Test {
    public static void main(String[] args) {
    }

    public static int binarySearch(int[] a, int target) {
        //1.定义两个指针,一个指向头一个指向尾
        int left = 0;
        int right = a.length - 1;
        //2.不断地循环搜索想要找到的元素
        //循环的终止条件就是头指针和尾指针中间不再含有数据
        while (left <= right) {
            //3.提取出头指针尾指针所包含数据的中心元素
            int mid = left + (right - left) / 2;
            //4.开始比较中心元素和所找元素的大小
            if (a[mid] > target) {
                //缩小右边界
                right = mid - 1;

            } else if (a[mid] < target) {
                //扩大左边界
                left = mid + 1;
            } else {
                //找到了,返回其mid索引
                return mid;
            }
        }
        //没找到,返回-1
        return -1;
    }
}
