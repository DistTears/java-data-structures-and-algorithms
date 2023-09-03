import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 11:14
 */
public class Test1 {
    public static void main(String[] args) {
        Test test = new Test();
        test.add(0, 0);
        test.add(1, 1);
        test.add(2, 2);
        test.add(1, 2);
        System.out.println(Arrays.toString(test.array));

    }
}
