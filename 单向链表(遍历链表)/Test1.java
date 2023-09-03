/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 17:58
 */
public class Test1 {
    public static void main(String[] args) {
        Test test = new Test();
        test.addFist(1);
        test.addFist(2);
        test.addFist(3);
        test.addFist(4);
        test.addFist(5);
        test.loop1(integer -> {
            System.out.print(integer);
        });
        System.out.println();
        for (Integer integer : test) {
            System.out.print(integer);
        }
    }
}
