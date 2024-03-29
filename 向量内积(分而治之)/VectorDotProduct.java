/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-03-29
 * Time: 18:05
 */
public class VectorDotProduct {

    public static int dotProduct(int[] vector1, int[] vector2) {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("两个向量的长度必须相等");
        }

        return dotProductHelper(vector1, vector2, 0, vector1.length - 1);
    }

    private static int dotProductHelper(int[] vector1, int[] vector2, int start, int end) {
        if (start == end) {
            return vector1[start] * vector2[start];
        }

        int mid = start + (end - start) / 2;

        int leftSum = dotProductHelper(vector1, vector2, start, mid);
        int rightSum = dotProductHelper(vector1, vector2, mid + 1, end);

        return leftSum + rightSum;
    }

    public static void main(String[] args) {
        int[] vector1 = {1, 2, 3, 4, 5};
        int[] vector2 = {6, 7, 8, 9, 10};

        int result = dotProduct(vector1, vector2);
        System.out.println("向量内积是: " + result);
    }
}

