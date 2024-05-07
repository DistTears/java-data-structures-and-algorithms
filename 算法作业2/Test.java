import java.math.BigInteger;
import java.util.Scanner;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-05-07
 * Time: 18:56
 */
/*
 *  编程求当n<=100时，n!的精确值。
 * =============================================================
 * 设计思路：
 * 由于n!的值很大，直接计算会溢出，所以需要使用高精度计算。
 * ---在这里我使用BigInteger对阶乘进行计算，从而得到更精确的结果
 * ============================================================
 * */
public class Test {
    public static void main(String[] args) {
        //输入流
        Scanner scanner = new Scanner(System.in);
        //输入n
        int n = scanner.nextInt();
        //进行从1到n的阶乘计算
        BigInteger result = factorial(BigInteger.valueOf(n));
        System.out.println(result.intValue());
    }

    //递归计算n的阶乘
    private static BigInteger factorial(BigInteger n) {
        if (n.compareTo(BigInteger.ONE) == 0) {
            return BigInteger.ONE;
        }
        //直接返回此n-1的值并递归调用
        return factorial(n.subtract(BigInteger.ONE)).multiply(n);
    }
}
