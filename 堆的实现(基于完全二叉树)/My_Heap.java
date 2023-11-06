import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-05
 * Time: 23:44
 */
/*
 * JAVA中堆的实现： - 底层是基于完全二叉树实现 - 在JAVA中优先级队列(PriorityQueue)就是一个堆
 * (在这里只实现大顶堆，小顶堆也是差不多的写法)
 * ====================================================================================
 * 堆中的最特别的方法：
 * heapify() - 建堆方法，可以将数组按照大顶堆的思想，进行排列
 * ------------------------------------------------------------------------------------
 * 什么是大顶堆？
 * ---就是在完全二叉树中，父节点的优先级或数值都一定是大于子节点的优先级或者数值
 * =====================================================================================
 * 堆中的一些常见方法：
 * 1.offer(E temle)方法 - 向堆的尾部插入元素
 * 2.poll()方法 - 删除堆中首部的元素
 * 3.poll(int index) - 删除堆中指定索引的元素
 * 4.replace(E temle) - 将堆中首部的元素进行替换
 * 5.peek() - 查找堆中首部的元素
 * 6.down(int index) - 执行下潜操作，将index索引位置的元素按照大顶堆的概念，向下移动
 * 7.up(int index) - 将index索引位置的元素按照大顶堆的概念，向上移动
 * 8.swap(int index1,int index2) - 将数组中index1和index2索引位置的元素进行交换
 * 9.isEmpty() - 判断堆空间是否为空
 * 10.isFull() - 判断堆空间是否为满
 */
@SuppressWarnings("all")
public class My_Heap {
    private int[] array;//堆的底层数组
    private int size;//堆中有效元素的个数

    /*
     * 构造方法：初始化堆的底层数组容量
     * */
    public My_Heap(int capacity) {
        array = new int[capacity];
    }

    /*
     * 构造方法：可以传入一个数组，并在创建对象的时候，自动按照大顶堆建堆
     * */
    public My_Heap(int[] array) {
        this.array = array;
        this.size = array.length;
        heapify();

    }

    /*
     * ====================================================================================
     * 方法作用：判断堆空间是否为满
     * */
    private boolean isEmpty() {
        return size == array.length;
    }

    /*
     * ====================================================================================
     * 方法作用：判断堆空间是否为空
     * */
    private boolean isFull() {
        return size == 0;
    }

    /*
     * ======================================================================================
     * 方法作用：建堆
     * 参数：要按照大顶堆概念进行重排的数组
     * return：无
     * 方法实现：
     * 1.首先，先去找到数组中的最后一个非叶子节点的索引
     * 2.然后，通过for循环调用down()下潜方法，将各个结点按照大顶堆的思想交换位置
     * 3.由于down()方法的思想是查看结点的子结点是否大于该结点进行交换，所以，循环的终止条件就是
     * ---循环到根节点，也就是索引为0
     * */
    private void heapify() {
        int last = (size / 2) - 1;//二叉树中最后一个非叶子节点的索引
        for (int i = last; i >= 0; i--) {
            down(i);//下潜
        }
    }

    /*
     * ======================================================================================
     * 方法作用：向堆中的尾部插入元素
     * */
    public boolean offer(int temle) {
        if (isFull()) {//堆空间为满
            return false;
        }
        array[size] = temle;//给数组size位置赋值
        size++;//并更新size大小
        up(size - 1);//并上浮新插入的元素，满足大顶堆
        return true;
    }

    /*
     * ======================================================================================
     * 方法作用：删除堆空间首部的元素
     * */
    public int poll() {
        if (isEmpty()) {//堆空间为空
            System.out.println("堆为空!");
            System.exit(0);
        }
        int top = array[0];//顶部元素
        swap(0, size - 1);//交换堆中首部和尾部的元素
        size--;//更新size
        down(0);//0索引元素执行下潜操作
        return top;

    }

    /*
     * ======================================================================================
     * 方法作用：删除堆空间中指定索引的元素
     * */
    public int poll(int index) {
        if (isEmpty()) {//堆空间为空
            System.out.println("堆为空!");
            System.exit(0);
        }
        int e = array[index];//顶部元素
        swap(index, size - 1);//交换堆中指定索引和尾部的元素
        size--;//更新size
        down(index);//index索引元素执行下潜操作
        return e;
    }

    /*
     * ======================================================================================
     * 方法作用：查找堆空间中的首部元素
     * */
    public int peek() {
        if (isEmpty()) {//堆空间为空
            System.out.println("堆为空!");
            System.exit(0);
        }
        return array[0];
    }

    /*
     * ========================================================================================
     * 方法作用：替换堆空间首部的元素
     * */
    public void replace(int temle) {
        array[0] = temle;//替换元素
        down(0);//执行下潜操作，保持大顶堆
    }

    /*
     * ============================================================================================
     * 方法作用：执行下潜操作
     * */
    private void down(int parent) {
        int left = parent * 2 + 1;//左子节点
        int right = left + 1;//右子节点
        int max = parent;//最大的那个结点
        if (left < size && array[left] > array[max]) {
            max = left;//左子节点大，更新
        }
        if (right < size && array[right] > array[max]) {
            max = right;//右子节点大，更新
        }
        if (max != parent) {
            swap(max, parent);//将父节点和最大的那个子节点交换
            down(max);//并向下继续进行交换，知道没有子节点或者已经比子节点大
        }
    }

    /*
     * ==============================================================================================
     * 方法作用：指定上浮操作
     * */
    private void up(int temle) {
        int child = size - 1;
        int parent = (child - 1) / 2;//父结点的索引
        while (child > 0) {//循环终止的条件就是到根结点
            if (array[parent] < array[child]) {
                array[child] = array[parent];//如果发现父节点比插入的子节点小，那么将父结点赋值为子节点的位置
            } else {
                break;//或者就是找到了那个要插入元素应该在的位置
            }
            child = parent;
        }
        array[child] = temle;
    }

    /*
     * =============================================================================================
     * 方法作用：交换数组的两个元素
     * 参数1：索引1
     * 参数2：索引2
     * return：无
     * */
    private void swap(int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        for (int i = -1; i <= array.length; i++) {
            if (i == -1) {
                sb.append("[");
            } else if (i == array.length) {
                sb.append("]");
            } else {
                sb.append(array[i] + " ");
            }
        }
        return sb.toString();
    }
}
