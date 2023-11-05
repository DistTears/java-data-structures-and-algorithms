/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-05
 * Time: 16:44
 */
public class Main {
    public static void main(String[] args) {
        My_BlockingQueue<Integer> blockingQueue = new My_BlockingQueue<>(3);
        Thread t1 = new Thread(() -> {
            System.out.println(System.currentTimeMillis() + "begin");
            try {
                blockingQueue.offer(1);
                System.out.println(blockingQueue);
                blockingQueue.offer(2);
                System.out.println(blockingQueue);
                blockingQueue.offer(3);
                System.out.println(blockingQueue);
                blockingQueue.offer(4, 5000);
                System.out.println(blockingQueue);
                System.out.println(System.currentTimeMillis() + "end");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }, "生产者");
        t1.start();//启动t1线程
        new Thread(() -> {
            try {
                blockingQueue.poll();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}
