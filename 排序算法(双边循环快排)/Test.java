import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 21:49
 */
public class Test {
    public static void main(String[] args) {
        int[] array = new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1};
        QuickSortDouble.quickSort(array);
        System.out.println(Arrays.toString(array));
    }
}
