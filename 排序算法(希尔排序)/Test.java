import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-22
 * Time: 19:30
 */
public class Test {
    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 7, 2, 4, 9, 6, 8};
        ShellSort.shellSort(arr, arr.length / 2);
        System.out.println(Arrays.toString(arr));
    }
}
