/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-01
 * Time: 22:56
 */
public class Test {
    public static void main(String[] args) {
        Main test = new Main();
        test.addFist(1);
        test.addFist(2);
        test.addFist(3);
        test.addFist(4);
        Main.Node node = test.addFist(5);
        System.out.println();
        for (Integer integer : test) {
            System.out.print(integer);
        }
        test.reverse(node);
        for (Integer integer : test) {
            System.out.print(integer);
        }
    }
}
