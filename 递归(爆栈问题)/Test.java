/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-17
 * Time: 13:52
 */
/*
 * 什么是递归的爆栈问题？
 * --- 类似与下面的这个的递归代码，递归函数里面的所具有的各种参数就被存放在栈中，只有当该函数return结束的时候
 * ---才会释放栈中的资源，当递归深入的层次过多的时候，就会造成爆栈问题，栈空间不足。
 * =============================================================================================
 * 要解决问题要使用Scala语言，要学习看p59递归
 * */
public class Test {
    public static int fun(int n) {
        if (n == 1) {
            return 1;
        }
        return n + fun(n - 1);
    }

    public static void main(String[] args) {
        //fun(15000);//当参数的值过大的时候就会发生爆栈的问题
    }
}
