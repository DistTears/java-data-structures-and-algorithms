/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 10:44
 */
/*
 * 在java底层实现数组数据结构的类
 * */
public class Test {
    int size = 0;//数组中有效元素的个数
    int capacity = 10;//数组的容量
    int[] array = new int[capacity];//初始的数组

    /*
     * 方法1:在数组中插入元素
     * 参数1:要插入元素的位置
     * 参数2:要插入的元素
     * 返回值:如果插入成功返回true,插入失败返回false
     */
    public boolean add(int index, int element) {
        if (index >= 0 && index <= size) {
            //1.首先把要插入位置后面的所有元素向后移动一位 - 更替数组
            System.arraycopy(array, index, array, index + 1, size - index);
            //2.把插入的元素插入到索引的位置
            array[index] = element;
            //3.给有效元素的个数+1
            size++;
            //4.并返回true
            return true;
        }
        //否则返回false
        return false;
    }
}
