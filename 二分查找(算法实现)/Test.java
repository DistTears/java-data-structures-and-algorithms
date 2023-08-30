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
}
