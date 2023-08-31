/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-08-31
 * Time: 17:30
 */
/*
 * 二分查找的改动:把原来的左闭右闭区间,转换成左闭右开区间
 * 算法问题: - 如果循环的终止条件改成left<=right就会发生死循环,为什么?
 * 解答:因为当left=right的时候,此时的mid就是right,如果此时对应的值依然大于target,那么就会
 * ---执行right=mid这句代码,又因为mid就是right所以造成死循环
 * */
public class Test {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println(binarySearch(arr, 3));
        System.out.println(binarySearch(arr, 8));
        System.out.println(binarySearch(arr, -1));
        System.out.println(binarySearch(arr, 9));
    }

    /*
     * 二分查找的算法实现
     * 参数1:要查询的数组
     * 参数2:要查询的元素
     * */
    public static int binarySearch(int[] a, int target) {
        //1.定义两个指针,一个指向头一个指向尾
        int left = 0;
        int right = a.length;// - 第一处改动,右边的边界是开的,并不包含,所以,右边界可以不用-1
        //2.不断地循环搜索想要找到的元素
        //循环的终止条件就是头指针和尾指针中间不再含有数据
        while (left < right) {// - 第二处改动,由于右边的边界是开的,不包含任何元素,所以右边界无需再进行比较
            //3.提取出头指针尾指针所包含数据的中心元素
            int mid = left + (right - left) / 2;
            //4.开始比较中心元素和所找元素的大小
            if (a[mid] > target) {
                //缩小右边界
                right = mid;// - 第三处改动,右边界是开的,区域内不包含边界元素,又因为mid的时候是大于要找寻的值
                // - 所以,直接让右边界=mid值就可以了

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
