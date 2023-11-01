import java.util.Deque;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-01
 * Time: 22:49
 */
public class Main {
    public static void main(String[] args) {
        My_ArrayDqueue<Integer> dqueue = new My_ArrayDqueue<>(10);//双端队列
        System.out.println("双端队列插入队头元素");
        dqueue.offerFirst(3);
        dqueue.offerFirst(2);
        dqueue.offerFirst(1);
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
        System.out.println("双端队列插入队尾元素");
        dqueue.offerLast(4);
        dqueue.offerLast(5);
        dqueue.offerLast(6);
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
        System.out.println("双端队列删除并返回队头元素");
        System.out.println(dqueue.pollFirst());
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
        System.out.println("双端队列删除并返回队尾元素");
        System.out.println(dqueue.pollLast());
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
        System.out.println("双端队列返回队头元素");
        System.out.println(dqueue.peekFirst());
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
        System.out.println("双端队列返回队尾元素");
        System.out.println(dqueue.peekLast());
        for (Integer i : dqueue) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("============================================================");
    }
}
