import java.util.Scanner;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-05-19
 * Time: 22:57
 */
/*
 * 题目：
 * 牛顿迭代法解方程,,a=1,b=2,c=3,d=4,求x在1附近的一个实根。
 * ====================================================================
 * 设计思路：
 * (1) 在1附近找任一实数作为x0的初值，我们取1.5，即x0 = 1.5
(2) 用初值 x0代入方程中计算此时的f(x0)及f′(x0)f'(x0)程序中用变量f描述方程的值，用fd描述方程求导之后的值。
(3) 计算增量 h=f/fd。
(4) 计算下一个 x : x = x 0 − h
(5) 用新产生的x替换原来的xo为下一次迭代做好准备。
(6) 若∣x−x0∣>=1 e − 5 则转到第 (3) 步继续执行，否则转到步骤 (7)。
(7) 所求x就是方程ax^3+bx^2+cx+d=0将其输出。
本程序的编写既可用 while，也可用 do...while，二者得到的结果是一样的，只是在赋初值时稍有不同。
while 结构需要先判定条件，即先判断 ∣ x − x 0 ∣ > = 1 e − 5是否成立，这样对于x，x0
* 我们要在1附近取两个不同的数值作为初值；
do...while 结构是先执行一次循环体，得到x的新值后再进行判定，这样程序开始只需给x赋初值。
这里我们采用 do...while 结构来实现。
 * ===================================================================
 * */
public class Test {
    public static float solution(float a, float b, float c, float d) {
        float x0 = 0;
        float f = 0;//变量f描述方程的值，
        float fd = 0;//用fd描述方程求导之后的值。
        float h = 0;
        float x = 1.5f;
        do {
            x0 = x;//用新产生的x替换原来的xo为下一次迭代做好准备。
            f = a * x0 * x0 * x0 + b * x0 * x0 + c * x0 + d;
            fd = 3 * a * x0 * x0 + 2 * b * x0 + c;
            h = f / fd;
            x = x0 - h;

        } while (Math.abs(x - x0) >= 1e-5);

        return x;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float a = scanner.nextFloat();
        float b = scanner.nextFloat();
        float c = scanner.nextFloat();
        float d = scanner.nextFloat();
        System.out.println("当a=" + a + ",b=" + b + ",c=" + c + "时，方程的解为：" + solution(a, b, c, d));
    }
}
