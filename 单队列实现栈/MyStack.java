import java.util.LinkedList;
import java.util.Queue;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-16
 * Time: 23:10
 */
/*
 * 单向链表对栈的实现 - 原题来自leetcode225
 * ===========================================================================
 * 栈     栈顶       栈低
 *                  1 2 3
 * 队列    队头       队尾
 * --------------------------------------------------------------------------
 * 首先，向栈中实现压栈操作，就是向队列中的队尾插入元素-queue.offer(1) queue.offer(2) queue.offer(3)
 * 然后，要想实现弹栈操作，我们需要将1 2 3，按照3 2 1弹出，又因为弹栈的时候，元素是从栈顶出去的，所以，
 * ---我们还需要将1 2 3，三个元素进行逆置，(怎么逆置呢？可以记录当前栈中元素的个数，根据元素的个数进行逆置)
 * */
class MyStack {
    LinkedList<Integer> queue = new LinkedList<>();//队列
    private int size = 0;//元素个数

    public void push(int x) {
        queue.offer(x);//向队尾插入元素
        for (int i = 0; i < size; i++) {
            queue.offer(queue.poll());//将最后一个元素的前面的元素逆置
        }
        size++;
    }

    public int pop() {
        size--;
        return queue.poll();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
