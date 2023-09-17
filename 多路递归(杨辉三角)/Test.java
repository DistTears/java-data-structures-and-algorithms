/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-17
 * Time: 17:06
 */
/*
 * 递归 - 杨辉三角
 * ===================================================
 * */
public class Test {
    public static void main(String[] args) {
        print(4);
    }

    /*
     * 递归的方法：返回一个第i行第j列应该具有的数字
     * 参数1：行数的索引
     * 参数2：列数的索引
     * return:数字
     * */
    public static int fun(int i, int j) {
        //当j==0(第一列),或者i==j的时候，值都是1
        if (j == 0 || i == j) {
            return 1;
        }
        //其他的情况，该值是上一行前一列元素和该列元素的和
        return fun(i - 1, j - 1) + fun(i - 1, j);
    }

    /*
     * 打印空格的方法
     * 参数1：杨辉三角的高度
     * 参数2：杨辉三角的行数
     * return:void
     * */
    public static void printSpace(int n, int i) {
        int num = (n - 1 - i) * 2;//根据行数和高度，计算出应该空的空格数
        for (int j = 0; j < num; j++) {
            System.out.print(" ");
        }
    }

    /*
     * 打印出杨辉三角的图形
     * 参数：杨辉三角的高度
     * */
    public static void print(int n) {
        for (int i = 0; i < n; i++) {
            printSpace(n, i);
            for (int j = 0; j <= i; j++) {
                System.out.printf("%-4d", fun(i, j));
            }
            System.out.println();
        }
    }
}
