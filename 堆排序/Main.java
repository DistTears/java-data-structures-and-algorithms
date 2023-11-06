/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-06
 * Time: 22:05
 */
public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{2, 7, 4, 3, 5, 1, 6};
        HeapSort sort = new HeapSort(arr);
        System.out.println(sort);
        sort.sort();
        System.out.println(sort);
    }
}
