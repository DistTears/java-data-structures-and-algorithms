import java.util.Scanner;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-30
 * Time: 22:00
 */
/*
 * 解决进制之间的转换问题:
 * 1.纯纯使用java中的自带方法进行解决(valueOf方法转换为10进制，Integer.toString()方法把10进制转换为其他任何进制)
 * */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//输入流
        String num = scanner.next();//输入一个数字(可以是任何进制的)
        int system = scanner.nextInt();//输入该数字的进制
        System.out.println(system + "进制" + "数字" + num + "的十进制是:" + Integer.valueOf(num, system));
        int newSystem = scanner.nextInt();//新的进制
        System.out.println("数字" +
                Integer.valueOf(num, system) + "的" + newSystem + "进制是:" +
                Integer.toString(Integer.valueOf(num, system), newSystem));
    }
}
