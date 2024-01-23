import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-23
 * Time: 18:05
 */
public class Test {
    public static void main(String[] args) {
        int[] array = new int[]{9, 8, 8, 7, 6, 6, 5, 4, -1, -2, -3};
        CountingSort.countingSort(array);
        System.out.println(Arrays.toString(array));
    }
}
