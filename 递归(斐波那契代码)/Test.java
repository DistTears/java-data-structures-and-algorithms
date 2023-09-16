/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-16
 * Time: 17:54
 */
/*
 * 递归 - 斐波那契数列
 *==================================================
 * 斐波那契数列就是1 1 2 3 5 8 13 21这样的数列，结果等于前两个值的和(除了第1个数和第2个数)
 * */
public class Test {
    public static void main(String[] args) {
        System.out.println(fib(4));
    }

    /*
     * 递归 - 斐波那契数列的方法
     * 参数：要求数列中第几个数字
     * */
    public static int fib(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }
}
