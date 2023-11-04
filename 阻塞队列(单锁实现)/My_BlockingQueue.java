import java.util.concurrent.TimeUnit;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-05
 * Time: 0:16
 */
/*
 * 阻塞队列的实现 - (基于单锁的实现)
 * =======================================================================
 * 该阻塞队列的实现所使用到的其他类和方法:
 * 1.TimeUtil - 时间类
 * (1).MILLISECONDS.toNanos(毫秒) - 能把毫秒转换为纳秒
 * 2.Condition - 类
 * (1).awaitNanos(long time)方法 -给定一个阻塞状态下最高等待的时间上限，单位是纳秒
 * */
public class My_BlockingQueue {
    public static void main(String[] args) {
    }
}
