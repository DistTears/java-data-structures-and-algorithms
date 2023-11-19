import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;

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
public class Test implements Iterable<Integer> {
    private int size = 0;//数组中有效元素的个数
    private int capacity = 10;//数组的容量
    int[] array = new int[capacity];//初始的数组

    /*
     * 方法1:在数组中插入元素
     * 参数1:要插入元素的位置
     * 参数2:要插入的元素
     * 返回值:如果插入成功返回true,插入失败返回false
     */
    public boolean add(int index, int element) {
        if (size == capacity) {
            checkAndGrow();
        }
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

    /*
     * 方法2:从数组中查询元素
     * 参数1:要查询元素的索引
     * */
    public int get(int index) {
        return array[index];
    }

    /*
     * 遍历的方法: - 使用函数式接口的方式遍历数组
     * 参数1:一个函数式接口Consumer
     * 方法说明:通过实例化函数式接口Consumer的对象,调用accept方法,并传入数组中的每一个元素
     * ---然后在使用foreach的时候就可以通过匿名内部类,对数组中的每一个元素进行操作
     * */
    public void foreach(Consumer<Integer> consumer) {
        for (int i = 0; i < size; i++) {
            consumer.accept(array[i]);
        }
    }


    /*
     * 遍历的方法: - 迭代器的方式遍历数组
     * 方法说明:让类去继承Iterable接口类通过重写迭代器接口中的抽象方法完成对数组的遍历
     * */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            int i = 0;//指针

            //该抽象方法的说明:
            //1.该抽象方法的作用是用于查询下一个是否还有元素,有就返回true,无则返回false
            //2.返回值设置:当i指针指向size位置的时候,代表结束,下面没有有效的数组元素
            @Override
            public boolean hasNext() {
                return i < size;
            }

            //该抽象方法的说明:
            //1.该抽象方法的作用是用于返回当前i索引的元素,并把此时的i指向下一个位置
            //2.返回值设置:就是i位置索引指向的元素
            @Override
            public Integer next() {
                return array[i++];
            }
        };
    }

    /*
     * 数组的遍历方法3: - 利用流的方式对数组进行遍历
     * 方法的返回值设置:方法的返回值是一个存放整型的流,由于我只希望遍历出数组中有效的数组元素
     * 作用:使用IntStream.of方法把数组编程流,然后调用该方法的返回值流中的遍历方法进行遍历数组
     * ---索引,of方法的参数使用数组的拷贝,拷贝array数组中0~size的元素,
     * ---细节:copyOfRange拷贝数组方法的参数是含左不含右的
     * */
    public IntStream intStream() {
        return IntStream.of(Arrays.copyOfRange(array, 0, size));
    }

    /*
     * 该方法的作用:删除数组中的指定索引的元素
     * 参数:指定元素的索引
     * 返回值:返回当前删除索引的元素
     * */
    public int remove(int index) {
        //记录下来索引的元素
        int removed = array[index];
        //判断索引的范围
        if (index < size - 1) {
            //1.把该索引后面的元素,都往前面移动 - 数组的拷贝
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        //2.删除覆盖住元素后,有效的元素个数-1
        size--;
        //3.返回被删除的索引元素
        return removed;
    }

    /*
     * 该方法的作用:当数组的有效元素超过最大容量的时候,会自动扩容
     * */
    public void checkAndGrow() {
        //1.设置数组的容量
        capacity += capacity >>> 1;
        //2.重新设置数组的容量
        int[] newArray = new int[capacity];
        //3.把原有的元素拷贝进新数组
        System.arraycopy(array, 0, newArray, 0, size);
        //4.把新数组赋值给原数组
        array = newArray;
    }
}
