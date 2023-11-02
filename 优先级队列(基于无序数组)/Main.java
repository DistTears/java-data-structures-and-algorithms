/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-02
 * Time: 13:42
 */
class Entry implements Priority {
    int val;
    int priority;

    @Override
    public int priority() {
        return priority;
    }

    public Entry(int val, int priority) {
        this.val = val;
        this.priority = priority;
    }
}

public class Main {
    public static void main(String[] args) {
        My_PriorityQueue<Entry> priorityQueue = new My_PriorityQueue<Entry>(10);//优先级队列
        priorityQueue.offer(new Entry(1, 5));
        priorityQueue.offer(new Entry(2, 4));
        priorityQueue.offer(new Entry(3, 9));
        priorityQueue.offer(new Entry(4, 2));
        priorityQueue.offer(new Entry(5, 1));
        System.out.println("======================================================");
        System.out.println(priorityQueue.poll().val);
        System.out.println(priorityQueue.poll().val);
        System.out.println(priorityQueue.poll().val);
        System.out.println(priorityQueue.poll().val);
        System.out.println("======================================================");
        System.out.println(priorityQueue.peek().val);
    }
}
