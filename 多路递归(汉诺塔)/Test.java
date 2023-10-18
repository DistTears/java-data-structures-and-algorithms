import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-17
 * Time: 15:51
 */
/*
 * 汉诺塔的题目：是一个源于硬度古老传说：大梵天创建世界时做了三根金刚石柱，
 * 在一根柱子从下往上按大小顺序排着65片黄金圆盘，大梵天命令婆罗门把圆盘重新摆放在另一根柱子上，
 * 并且规定 - 1.一次只能移动一个圆盘 2.小圆盘上不能放大圆盘
 * =============================================================================
 * 算法思路：
 * ---首先假设a柱上有n个盘子，那么第一步先把a盘上的n-1个盘子通过c柱放在b柱上，
 * ---然后把a盘上第n个盘子放到c柱子上
 * ---最后b柱上的盘子再通过a盘送到c盘上
 * */
public class Test {
    static LinkedList<Integer> a = new LinkedList<>();//表示A柱子
    static LinkedList<Integer> b = new LinkedList<>();//表示B柱子
    static LinkedList<Integer> c = new LinkedList<>();//表示C柱子
    static int count = 0;

    /*
     * 初始化a柱子上的盘子 - 把1———n个盘子从大到小垒叠在a柱子上
     * */
    public static void initA(int n) {
        for (int i = n; i >= 1; i--) {
            a.addLast(i);
        }
    }

    /*
     * 递归处理汉诺塔问题的方法
     * 参数1：A柱子上一共有的盘子的个数
     * 参数2：源柱子
     * 参数3：过渡柱子
     * 参数4：目标柱子
     * return:要求返回一共需要的次数
     * */
    private static void fun(int n, LinkedList<Integer> a, LinkedList<Integer> b, LinkedList<Integer> c) {
        //递归跳出的条件 当n==0的时候
        if (n == 0) {
            return;
        }
        //先把a柱子上的n-1个盘子通过c柱子放在b柱子上
        fun(n - 1, a, c, b);
        //然后把a柱子上的第n个盘子直接放在c柱子上
        c.addLast(a.removeLast());
        print();
        //再把b柱子上的n-1个盘子通过a柱子放在c柱子上
        fun(n - 1, b, a, c);

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//输入流
        System.out.println("请输入盘子的个数：");
        int n = scanner.nextInt();
        initA(n);//初始化A柱子
        fun(n, a, b, c);//递归求解一共需要的次数
    }

    public static void print() {
        System.out.println("=======================");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }


}
