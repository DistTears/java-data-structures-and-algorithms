import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-06
 * Time: 16:17
 */

/*
 * 类的作用：这是一个基于链表实现的栈
 * 类的属性：因为是基于链表实现的栈，所以有三个属性 1.栈的容量 2.栈中有效元素的个数 3.底层链表的头指针
 * 类的方法：1.push()-压栈 2.pop()-弹栈 3.peek()-弹栈，但是不删除那个元素 4.isEmpty()-判断栈空间是否为空
 * ---5.isFull()-判断栈空间是否已经满了
 * */
public class ArrayStack<E> implements Iterable<E> {
    private int capacity;//栈的容量
    private int top;//数组指向顶部的top指针
    private E[] array;//底层的数组

    @SuppressWarnings("all")
    public ArrayStack(int capacity) {
        this.capacity = capacity;
        array = (E[]) new Object[capacity];
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int p = top;

            @Override
            public boolean hasNext() {
                return p > 0;
            }

            @Override
            public E next() {
                return array[--p];
            }
        };
    }


    /*
     * 方法作用：将指定的元素，压入栈空间中(压栈)
     * 参数：无
     * return：如果栈空间是满的，那么return false，否则，return true
     * 方法实现：首先，判断栈中有效的元素个数，是否等于栈空间的容量，如果等于直接return false
     * ---否则，就向top指针的位置添加元素，然后，top指针要+1
     * */
    public boolean push(E val) {
        if (isFull()) {//处理栈空间为满的情况
            return false;
        }
        array[top++] = val;
        return true;
    }

    /*
     * 方法作用：返回栈中顶部的元素，并弹出该元素(弹栈)
     * 参数：无
     * return：栈中顶部的元素
     * 方法实现：return 栈中top指针-1位置索引的元素，并且让栈顶指针top-1
     * */
    public E pop() {
        if (isEmpty()) {//处理栈空间为空的情况
            return null;
        }
        return array[--top];
    }

    /*
     * 方法作用：返回栈中顶部的元素，但是不弹出该元素
     * 参数：无
     * return：栈中顶部的元素
     * 方法实现：直接return top指针-1索引的元素
     * */
    public E peek() {
        if (isEmpty()) {//处理栈空间为空的情况
            return null;
        }
        return array[top - 1];
    }

    /*
     * 方法作用：判断栈空间是否是空的
     * 参数：无
     * return：如果栈空间是空的，那么return true，否则，return false
     * 方法的实现：判断栈中栈顶指针的指向是否是0
     * */
    public boolean isEmpty() {
        return top == 0;
    }

    /*
     * 方法作用：判断栈空间是否已经满了
     * 参数：无
     * return：如果栈空间满了，return true，否则，return false
     * 方法实现：如果栈顶指针top的大小等于数组的容量，那么说明栈空间已经满了
     * ---否则，则没满
     * */
    public boolean isFull() {
        return top == capacity;
    }
}
