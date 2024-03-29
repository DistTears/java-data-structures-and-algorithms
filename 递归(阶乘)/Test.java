/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-11
 * Time: 23:42
 */

public class Test {
    /*
     * 阶乘的递归代码
     * 参数：n!中的n
     * 方法的实现：把求n的阶乘可以分为两个小部分 1.当n=0或者1的时候return 1; 2.当n>=2的时候,则return n * factorial(n - 1)
     * ---则第一部分就是递归终止的条件
     * */
    public static int factorial(int n) {
        //递归终止的条件
        if (n == 0 || n == 1) {
            return 1;
        } else {
            //开始递归
            return n * factorial(n - 1);
        }
    }
    /*
    上述递归代码的层叠代码
     public static int factorial(int n = 3) {
            //开始递归
            return 3 * public static int factorial(int n = 2) {
            //开始递归
            return 2 * public static int factorial(int n = 1) {
        //递归终止的条件
            return 1;
    }
    }
    }
    * */

    public static void main(String[] args) {
        System.out.println(factorial(9));
    }
}
