/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-02
 * Time: 22:09
 */
/*
 * 寻找极限元素的二分查找版本的概述:
 * ---寻找极限元素就是,在一个数组中寻找一个<=要查询元素的最右边的元素的索引
 * ---或者,在一个数组中寻找一个>=要查询元素的最左边的元素的索引
 * ======================================================================
 * 为什么说是上篇寻找重复元素极限的优化?
 * 1.因为这个版本相比上篇代码的代码量更少了
 * 2.这个版本如果找到元素了,可以返回该元素的最左或者最右的索引
 * 3.这个版本如果没有找到元素,那么会返回比这个元素要大的最左边的元素,
 * ---或者返回一个比该元素要小的最右边的元素
 * */
public class Test {
    public static void main(String[] args) {
        System.out.println(binarySearch1(new int[]{1, 2, 3, 4, 5, 5, 7}, 6));
        System.out.println(binarySearch2(new int[]{1, 2, 3, 5, 5, 5, 7}, 4));
    }

    /*
     * 该二分索引,在找不到元素的情况下,会返回最右边那个<=target的元素的索引
     * */
    public static int binarySearch1(int[] a, int target) {
        //1.定义两个指针,一个指向头一个指向尾
        int left = 0;
        int right = a.length - 1;
        //2.不断地循环搜索想要找到的元素
        //循环的终止条件就是头指针和尾指针中间不再含有数据
        while (left <= right) {
            //3.提取出头指针尾指针所包含数据的中心元素
            int mid = (right + left) >>> 1;
            //4.开始比较中心元素和所找元素的大小
            if (a[mid] > target) {
                //缩小右边界
                right = mid - 1;
            } else {
                //扩大左边界
                left = mid + 1;
            }
        }
        //找到了返回target最右边的索引
        //没找到,返回比target小的元素最右边的索引
        return left - 1;
    }

    /*
     * 这个版本的二分查找能够在找不到元素的情况下,返回一个>=target最左边的元素
     * */
    //{1, 2, 3, 5, 5, 5, 7}
    public static int binarySearch2(int[] a, int target) {
        //1.定义两个指针,一个指向头一个指向尾
        int left = 0;
        int right = a.length - 1;
        //2.不断地循环搜索想要找到的元素
        //循环的终止条件就是头指针和尾指针中间不再含有数据
        while (left <= right) {
            //3.提取出头指针尾指针所包含数据的中心元素
            int mid = (right + left) >>> 1;
            //4.开始比较中心元素和所找元素的大小
            if (a[mid] >= target) {
                //缩小右边界
                right = mid - 1;
            } else if (a[mid] < target) {
                //扩大左边界
                left = mid + 1;
            }
        }
        //找到了返回target最左边的索引
        //没找到,返回>target最左边的索引
        return left;
    }
}
