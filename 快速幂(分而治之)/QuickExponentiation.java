/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-19
 * Time: 19:55
 */
/*
 * 快速幂问题的简述： - 自己实现pow()方法，并且该方法可以同时处理幂是负数，偶数或者奇数，时间复杂度更低
 * ===========================================================================================
 * 核心思想： - 分而治之：
 * ---例如：2^16，可以分为2^8 * 2^8，
 * ---2^8可以继续分解为2^4 * 2^4，2^4可以继续分解为2^2 * 2^2，
 * ---2^2可以继续分解为2^1 * 2^1，
 * ---按照正常的pow()方法来说需要乘16次，时间复杂度会很高，但是采用分治的方法只需要乘以四次
 * ===========================================================================================
 * */
public class QuickExponentiation {
    public double myPow(double x, long n) {
        if (n == 0) {
            return 1.0;
        }
        if (n == 1) {
            return x;
        }
        //处理分为当幂为负数和正数的时候
        if (n < 0) {
            //当幂为负数的时候
            long p = n;//先记录幂，这里采用long，因为n可能是-2147483648
            p = -p;//将负幂变为正幂
            return 1 / myPow(x, p);//调用快速幂方法，求出1/x^p
        } else {
            //当幂为正数的时候，又可以分为幂为偶数或者奇数
            double y = myPow(x, n / 2);
            if ((n & 1) == 1) {
                //说明n为奇数
                return x * y * y;
            } else {
                //说明n为偶数
                return y * y;
            }
        }
    }

   /* public static void main(String[] args) {
        System.out.println(new QuickExponentiation().myPow(2, 16));
        System.out.println(new QuickExponentiation().myPow(2, 10));
        System.out.println(new QuickExponentiation().myPow(2, 0));
        System.out.println(new QuickExponentiation().myPow(2, -2));
        System.out.println(new QuickExponentiation().myPow(2, -2147483648));
        System.out.println(new QuickExponentiation().myPow(2.1, 3));
    }*/
   public static void main(String[] args) {
       System.out.println(new QuickExponentiation().myPow(2, 8));
       System.out.println(new QuickExponentiation().myPow(3, 9));
   }
}
