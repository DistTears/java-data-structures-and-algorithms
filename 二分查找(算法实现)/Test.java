/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-08-29
 * Time: 18:29
 */
/*
 * 二分查找的算法描述:
 * 前提条件:在一个有序(可以递增可以递减)的数组或则集合中,去查找一个元素target,如果找到了则返回它的索引值,如果没找到则返回-1
 * 操作:定义两个指针,一个i=0(首指针)一个j=n-1(尾指针),并计算出两个指针的中心索引mid=i+(j-i)/2(能够更见安全,因为i+j可能超出int的最大范围)
 * 然后得出mid的索引后,找出mid在数组中对应的值进行比较,1.如果arr[mid]>target,说明想要找到值还在mid索引的左边,就可以缩小
 * 右边界(j = mid-1),如果arr[mid]<target,说明想要找到的值还在mid索引的右边,就可以缩小左边界(i=mid+1),
 * 当然如果arr[mid]=target,那么表明该值已经找到,此时的mid就是要找元素的索引值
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
