/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-11
 * Time: 23:56
 */

public class Test {
    /*
     * 使用递归反向打印字符串的方法
     * 参数:字符串
     * 方法的实现：将打印的语句放在递归语句的后面就可以完成从字符串的尾部开始打印
     * ---递归的终止条件就是循环到字符串的末尾结束
     * */
    public static void fun(int n, String str) {
        if (n == str.length()) {
            return;
        }
        fun(n + 1, str);
        System.out.println(str.charAt(n));
    }

    public static void main(String[] args) {
        fun(0, "abcd");
    }
}
