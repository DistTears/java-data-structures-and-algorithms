import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-23
 * Time: 20:47
 */
public class Test {
    public static void main(String[] args) {
        String[] s = new String[]{"456", "123", "678", "321", "987"};
        RadixSort.radixSort(s);
        System.out.println(Arrays.toString(s));
    }
}
