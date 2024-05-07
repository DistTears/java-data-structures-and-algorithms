import java.util.Scanner;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-05-07
 * Time: 18:23
 */
/*
编写算法，打印具有下面规律的图形（行数n可以从键盘输入，展示n=5、6时程序的运行结果）。

1

5  2

8  6  3

10 9  7  4
=============================================================
i:0 j<4 j:0 00 j:1 11 j:2 22 j:3 33
i:1 j<3 j:0 10 j:1 21 j:2 22
i:2 j<2 j:0 20 j:1 32
i:3 j<1 j:0 30
设计思路：
先用一个数组按此顺序存储数据，再正常输出；

为数组赋值，也要用循环 用斜行、列描述循环方向。 斜行i取值(1~n) 列j取值(1~n+1-i)

斜[1，1]—a[1,1] 斜[1，2]—a[2,2] 斜[1，3]—a[3,3] 斜[1，4]—a[4,4]

斜[2，1]—a[2,1] 斜[2，2]—a[3,2] 斜[2，3]—a[4,3]

斜[3，1]—a[3,1] 斜[3，2]—a[4,2]

斜[4，1]—a[4,1]

列号相同； 斜行a[i，j]->正常a[r，c] c=j，r=j+i-1 行号(显然行号与列号有关) i to n

[ ]第1斜行，对应行号1—n，行号与列号j同；
第2斜行，对应行号2—n，行号比列号j大1；
第3斜行，对应行号3—n，行号比列号j大2；
===============================================================================
* */
public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//输入流
        int n = scanner.nextInt();//输入指定的n
        int[][] a = new int[n][n];//定义一个n行n列的二维数组
        int num = 1;//放入的值
        //遍历行
        for (int i = 0; i < n; i++) {
            //遍历列
            for (int j = 0; j < n - i; j++) {
                //放入元素5
                a[i + j][j] = num;
                num++;
            }
        }
        //打印二维数组
        for (int i = 0; i < n; i++) {
            //换行
            System.out.println();
            for (int j = 0; j < n; j++) {
                if (a[i][j] != 0) {
                    //打印非0元素
                    System.out.print(a[i][j] + " ");
                }
            }
        }
    }

}
