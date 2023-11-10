/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-10
 * Time: 23:52
 */
public class Main {
    public static void main(String[] args) {
        String[] array = {"2", "1", "-", "3", "*"};//后缀表达式
        Solution solution = new Solution();
        TreeNode root = solution.suffixExpressionsTree(array);
        solution.TreeSort(root);
    }
}
