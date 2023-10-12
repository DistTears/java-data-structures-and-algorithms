import java.util.Stack;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-12
 * Time: 23:11
 */
/*
 * 本类实现的是：使用双栈去实现队列 -leetcode232题
 * ======================================================================================
 * 队头              队尾
 * 栈顶 栈底      栈底 栈顶
 * ---------------------------------------------------------------
 * 思想实现：根据上面图示可以知道，我们可以将一个栈顶去当作 队列的头部 将另一个栈顶去当作队列的尾部
 * ---入队：当向队列的尾部插入元素的时候，实则就是向第二个栈插入元素
 * ---出队：当要把队列中的元素进行提取的时候，实则就是找第一个栈，让其弹栈(当然，这是有个前提条件的：在调用该方法之前
 * 需要把第二个栈的元素通过弹栈的方式，插入到第一个栈中，队列是先进先出，插入第二个栈比如：1 2 3 4，那么应该出的顺序
 * 是 1 2 3 4，如果直接使用第二个栈进行弹栈，输出的是4 3 2 1，所以，将4 3 2 1，再次插入第一个栈中，就是 1 2 3 4
 * 这样出队的顺序才是1 2 3 4).
 * ---出队但不删除元素：在出队的基础上，修改成不删除元素即可
 * ---判断队列是否为空：两个栈都为空的时候，队列为空
 * */
public class MyQueue {
    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();

    public MyQueue() {

    }

    public void push(int x) {
        stack2.push(x);//根据分析，入队操作，直接就是处于队尾栈的压栈操作
    }

    public int pop() {
        if(stack1.isEmpty()){
            while(!stack2.isEmpty()){
                stack1.push(stack2.pop());
            }
        }
        return stack1.pop();
    }

    public int peek() {
        if(stack1.isEmpty()){
            while(!stack2.isEmpty()){
                stack1.push(stack2.pop());
            }
        }
        return stack1.peek();
    }

    public boolean empty() {
        return stack1.isEmpty()&&stack2.isEmpty();
    }
}
