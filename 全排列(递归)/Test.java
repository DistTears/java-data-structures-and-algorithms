import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        String[] array = {"1", "2", "3", "4", "5", "6"};
        List<String> result = new ArrayList<>();
        permute(array, result, 0);

        // 输出长度为2的组合
        for (String combination : result) {
            if (combination.length() == 2) {
                System.out.println(combination);
            }
        }
    }

    public static void permute(String[] array, List<String> result, int index) {
        if (index == array.length) {
            StringBuilder sb = new StringBuilder();
            for (String s : array) {
                sb.append(s);
            }
            result.add(sb.toString());
        } else {
            for (int i = index; i < array.length; i++) {
                // 交换当前元素和第index元素
                swap(array, index, i);
                // 递归调用，固定第index+1位
                permute(array, result, index + 1);
                // 恢复原数组，以便下一次循环
                swap(array, index, i);
            }
        }
    }

    public static void swap(String[] array, int i, int j) {
        String temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
