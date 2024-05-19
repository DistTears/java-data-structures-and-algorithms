import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Scanner;

public class Wayfour {
    public static synchronized BigInteger Wayfour(int num) {
        ArrayList list = new ArrayList();
        list.add(BigInteger.valueOf(1));
        for (int i = list.size(); i <= num; i++) {
            BigInteger lastfact = (BigInteger) list.get(i - 1);
            BigInteger nextfact = lastfact.multiply(BigInteger.valueOf(i));
            list.add(nextfact);
        }
        return (BigInteger) list.get(num);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(Wayfour.Wayfour(99));
    }
}
