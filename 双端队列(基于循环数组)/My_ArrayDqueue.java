import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-31
 * Time: 23:35
 */
/*
 * 双端队列的实现: - 一个基于循环数组的实现
 * ====================================================================================
 * 实现该双端队列的另类的方法:
 * ---因为该双端队列的底层使用的是循环数组，为了让存入和取出元素的时候的索引，能够在该数组内进行，而不越界
 * ---所以，我们定义了一个inc和onc方法，用于当该索引不在数组的有效范围内的时候，变换该索引。
 * ========================================================================================
 * 要注意(以前没注意的事项:) - 当使用到引用类型的数值的时候，当该引用变量不需要的时候，要及时将其进行释放
 * ---以免于再次调用从而产生错误，就是将其置于null
 * */
@SuppressWarnings("all")
public class My_ArrayDqueue<E> implements Iterable<E> {
    //双端队列底层的数组
    E[] array;
    int head;//队头指针
    int tile;//队尾指针

    /*
    ==============================================================================================
     * 构造方法的作用：为双端队列的底层的数组初始化空间大小
     * */
    public My_ArrayDqueue(int capacity) {
        array = (E[]) new Object[capacity + 1];
    }

    /*
     * ============================================================================================
     * 方法的作用：重写迭代器，遍历此双端队列
     * */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int i = head;

            @Override
            public boolean hasNext() {
                return i != tile;
            }

            @Override
            public E next() {
                E e = array[i];
                i = onc(i);
                return e;
            }
        };
    }

    /*
    =================================================================================================
     * 方法的作用：转换索引-1小于数组索引为有效的索引
     * 参数：的此时要转换的索引
     * return：被转换后的索引值
     * 方法实现：如果要转换的索引-1小于0的话，那么就return数组尾部的索引
     * ---如果要转换的索引-1依然>=0的话，那么就直接return 该索引的--
     * */
    private int inc(int index) {
        if (index - 1 < 0) {
            return array.length - 1;
        } else {
            return index - 1;
        }
    }

    /*
    =================================================================================================
     * 方法的作用：转换索引+1大于数组索引为有效的索引
     * 参数：的此时要转换的索引
     * return：被转换后的索引值
     * 方法实现：如果要转换的索引+1大于数组长度的话，那么就return0
     * ---如果要转换的索引+1依然<数组长度的话，那么就直接return 该索引的++
     * */
    private int onc(int index) {
        if (index + 1 >= array.length) {
            return 0;
        } else {
            return index + 1;
        }
    }

    /*
     *======================================================================================
     * 方法的作用：判断双端队列是否为空
     * 参数：无
     * return：boolean类型的变量
     * 方法实现：当head头指针指向tile尾指针的时候，说明双端队列为空
     * */
    public boolean isEmpty() {
        return head == tile;
    }

    /*
     * =====================================================================================
     * 方法的作用：判断双端队列是否为满
     * 参数：无
     * return：boolean类型的变量
     * 方法实现：首先第一种情况，当tile比head指针要大的时候，如果为满，那么说明tile处于的位置一定是空的，而且
     * ---一定在head指针的前一个位置，那么当tile - head == array.length-1的时候，说明双端队列为满
     * ---其次，第二种情况，当head比tile指针大的时候，说明在去除元素的时候，head--移到数组的尾部
     * ---当head-tile==1的时候，说明它们两个挨边，也是双端队列为满
     * ---最后，当tile==head的时候，说明双端队列为空为空
     * */
    public boolean isFull() {
        if (tile > head) {
            return tile - head == array.length - 1;
        } else if (tile < head) {
            return head - tile == 1;
        } else {
            return false;
        }
    }

    /*
     * ===================================================================================
     * 方法的作用：向双端队列的队头插入元素
     * 参数：要插入的元素
     * return：如果插入成功则返回true，否则返回false
     * 方法实现：首先判断队列是否为满，如果为满，那么就不能插入该元素，return false
     * ---如果队列不为满，那么就向head--索引的位置插入该元素，
     * */
    public boolean offerFirst(E eleme) {
        if (isFull()) {
            System.out.println("双端队列为满!");
            return false;
        }
        head = inc(head);
        array[head] = eleme;
        return true;
    }

    /*
     * ===================================================================================
     * 方法的作用：向双端队列的队尾插入元素
     * 参数：要插入的元素
     * return：如果插入成功则返回true，否则返回false
     * 方法实现：首先判断队列是否为满，如果为满，那么就不能插入该元素，return false
     * ---如果队列不为满，那么就向tile++索引的位置插入该元素，
     * */
    public boolean offerLast(E eleme) {
        if (isFull()) {
            System.out.println("双端队列为满!");
            return false;
        }
        array[tile] = eleme;
        tile = onc(tile);
        return true;
    }

    /*
     * =====================================================================================
     * 方法作用：双端队列删除队头的元素
     * 参数：无
     * return：要删除的队头的元素
     * 方法实现：首先，如果双端队列为空，那么给出提示，并直接退出虚拟机
     * ---如果双端队列不为空，那么先取出head索引位置的元素，然后让head指针++，并使用onc方法，
     * ---更新head指针的值
     * */
    public E pollFirst() {
        if (isEmpty()) {
            System.out.println("双端队列为空!");
        }
        E e = array[head];
        array[head] = null;//help GC - 垃圾回收
        head = onc(head);
        return e;
    }

    /*
     * =====================================================================================
     * 方法作用：双端队列删除队尾的元素
     * 参数：无
     * return：要删除的队头的元素
     * 方法实现：首先，如果双端队列为空，那么给出提示，并直接退出虚拟机
     * ---如果双端队列不为空，那么先取出head索引位置的元素，然后让head指针++，并使用onc方法，
     * ---更新head指针的值
     * */
    public E pollLast() {
        if (isEmpty()) {
            System.out.println("双端队列为空!");
        }
        tile = inc(tile);
        E e = array[tile];
        array[tile] = null;//help GC
        return e;
    }

    /*
     * =====================================================================================
     * 方法作用：双端队列查看队头的元素
     * 参数：无
     * return：要查看的队头的元素
     * 方法实现：直接返回head索引位置的值即可
     * */
    public E peekFirst() {
        if (isEmpty()) {
            System.out.println("双端队列为空!");
        }

        return array[head];
    }

    /*
     * =====================================================================================
     * 方法作用：双端队列查看队头的元素
     * 参数：无
     * return：要查看的队头的元素
     * 方法实现：直接返回tile - 1索引位置的值即可
     * */
    public E peekLast() {
        if (isEmpty()) {
            System.out.println("双端队列为空!");
        }

        return array[inc(tile)];
    }
}
