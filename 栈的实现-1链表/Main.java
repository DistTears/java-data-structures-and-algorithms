/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-06
 * Time: 16:41
 */
public class Main {
    public static void main(String[] args) {
        LinkedListStack<Integer> stack = new LinkedListStack<>(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        for (Integer integer : stack) {
            System.out.print(integer + " ");
        }
        System.out.println();
        System.out.println(stack.pop());
        for (Integer integer : stack) {
            System.out.print(integer + " ");
        }
        System.out.println();
        System.out.println(stack.peek());
        for (Integer integer : stack) {
            System.out.print(integer + " ");
        }
    }
}
