/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-03-29
 * Time: 17:52
 */

public class FindMax {

    public static void main(String[] args) {
        int[] arr = new int[]{49, 38, 65, 97, 76, 13, 127, 49, 55, 4};

        int max = findMax(arr);

        System.out.println(max);
    }

    public static int findMax(int[] arr) {
        int max = Max(arr, 0, arr.length - 1);

        return max;
    }

    public static int Max(int[] arr, int index1, int index2) {
        if (index1 == index2) {
            return arr[index1];
        } else {
            int len = (index1 + index2) / 2;
            int leftMax = Max(arr, index1, len);
            int rightMax = Max(arr, len + 1, index2);

            return leftMax > rightMax ? leftMax : rightMax;
        }
    }
}
