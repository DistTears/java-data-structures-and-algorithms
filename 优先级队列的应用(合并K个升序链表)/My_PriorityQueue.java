/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-03
 * Time: 9:32
 */
/*
 * 基于小顶堆实现的优先级队列
 * */
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

@SuppressWarnings("all")
public class My_PriorityQueue {
    ListNode[] array;//优先级队列底层的无序数组
    int size;//优先级队列中有效元素的个数

    /*
    ============================================================================================
    方法作用：指定优先级队列的容量
    * */
    public My_PriorityQueue(int capaity) {
        array = new ListNode[capaity];
    }

    /*
     * =======================================================================================
     * 方法作用：判断优先级队列是否为空
     * */
    public boolean isEmpty() {
        return size == 0;
    }

    /*
     * =======================================================================================
     * 方法作用：判断优先级队列是否为满
     * */
    public boolean isFull() {
        return size == array.length;
    }

    /*
     * ========================================================================================
     * 方法作用：向优先级队列中插入元素
     * */
    public boolean offer(ListNode temle) {
        if (isFull()) {
            System.out.println("队列为满!");
            return false;
        }
        int c = size++;//子节点
        int parent = (c - 1) / 2;//计算子节点的父节点
        while (c > 0 && temle.val < array[parent].val) {
            array[c] = array[parent];//父节点更新
            c = parent;
            parent = (c - 1) / 2;//继续上浮
        }
        array[c] = temle;//最后c的索引位置，就是要插入元素的位置
        return true;
    }

    /*
     * ========================================================================================
     * 方法作用：返回并删除优先级队列中处于队头的元素(优先级最高的那个元素)
     * */
    public ListNode poll() {
        if (isEmpty()) {
            System.out.println("队列为空!");
            System.exit(0);
        }
        swap(0, size - 1);//将根结点和最后一个结点进行交换
        ListNode e = array[--size];
        down(0);//下沉操作
        return e;
    }

    /*
     * 下沉操作 - 保持大顶堆的正确性
     * */
    private void down(int parent) {
        int left = 2 * parent + 1;//左子节点
        int right = left + 1;//右子节点
        int min = parent;//最大的那个结点
        if (left < size && array[left].val < array[min].val) {
            min = left;//更新min
        }
        if (right < size && array[right].val < array[min].val) {
            min = right;//更新
        }
        if (min != parent) {
            swap(parent, min);//父节点和最大的那个子结点交换
            down(min);//并继续下沉递归
        }
    }

    /*
     * 交换方法
     * */
    private void swap(int i, int j) {
        ListNode temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

}

