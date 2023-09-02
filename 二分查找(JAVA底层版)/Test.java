/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-02
 * Time: 18:50
 */
/*
 * 在JAVA底层的二分查找方法中,对原二分查找没找到的情况进行了优化
 * ---原二分查找如果没找的的话就会返回-1,但是,在java底层的二分查找中,如果没找到会返回一个负数
 * ---这个负数的值就是 = - (在原数组中应该插入的位置) - 1
 * ===================================================================================
 * 在二分查找中,最后如果没找到的情况下,left左指针所对应的索引就是该数字在原数组中应该存在的位置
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
        /*
        * 改动细节:此时left所对应的索引就是该数字在原数组中应该插入的位置
        * */
        //没找到,返回该数字在原数组应该插入的位置-1
        return -(left + 1);
    }
}
