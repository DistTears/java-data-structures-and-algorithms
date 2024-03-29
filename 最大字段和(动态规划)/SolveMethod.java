/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-03-29
 * Time: 18:31
 */

/**
 * 传入一组数组
 * 输出数组最大子段
 *
 * 最大子段和问题
 * 将最大子段和假定为b[j] 则b[j]=max{b[j-1]+a[j],a[j]}
 * @author FAIZ
 *
 */
public class SolveMethod {

    public static void main(String[] args) {
        int[] array = {-2, 11, -4, 13, -5, -2};//定义待求数组
        System.out.println("动态规划算法最优值:" + Solve(array));
    }

    /**
     * 核心算法
     */
    public static int Solve(int[] array) {
        int max = 0;//定义最大值作为返回值
        int length = array.length;//获取长度
        int[] result = new int[length];//定义最大和 结果集
        result[0] = array[0];//第一位赋值
        for (int n = 1; n < length; n++) {//第一位进行了赋值，因此从第二位a[1]开始遍历，遍历到a[length-1]
            result[n] = Max(result[n - 1] + array[n], array[n]);
            if (max < result[n]) {
                max = result[n];
            }
        }
        return max;
    }

    /**
     * 计算最大值
     */
    public static int Max(int a, int b) {
        int max = 0;
        max = a > b ? a : b;
        return max;
    }
}
