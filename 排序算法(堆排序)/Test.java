import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 17:48
 */
public class Test {
    public static void main(String[] args) {
        int[] array = new int[]{5, 4, 3, 2, 1};
        HeapSort sort = new HeapSort(array);
        sort.sort();
        System.out.println(Arrays.toString(array));
    }
}
