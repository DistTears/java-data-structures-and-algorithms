/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 22:41
 */
public class Test1 {
    public static void main(String[] args) {
        Test test = new Test();
        test.addFist(1);
        test.addFist(2);
        test.addFist(3);
        test.addFist(4);
        test.addFist(5);
        test.insert(0, 2);
        for (Integer integer : test) {
            System.out.println(integer);
        }
    }
}
