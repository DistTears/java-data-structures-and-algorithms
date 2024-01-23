import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-23
 * Time: 18:34
 */
public class Test {
    public static void main(String[] args) {
        int[] array = new int[]{98, 8, 7, 6, 5, 4, 3, 2, 1};
        BucketSort.bucketSort1(array);
        System.out.println("时间换空间:" + Arrays.toString(array));
    }
}
