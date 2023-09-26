import java.util.ArrayList;
import java.util.List;

public class Test {
    /*
    这个递归方法会不断地生成排列，每次固定一个元素，然后对剩余的元素进行递归排列。
    当递归深度达到数组长度时，表示已经生成了一个完整的排列，将其添加到结果列表中。
    递归返回后，会将之前交换的元素还原，以便进行下一次循环。这样不断地交换和递归，
    最终会生成所有可能的排列。最后，代码会输出长度为2的排列组合。
    * */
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
        //这是permute方法的声明，它接受一个字符串数组array，一个用于存储排列结果的列表result，以及一个当前递归深度的索引index。
        if (index == array.length) {
            //这是一个条件判断语句，检查当前递归深度index是否等于数组的长度。如果是，表示已经生成了一个完整的排列，进入条件内部执行。
            StringBuilder sb = new StringBuilder();
            // 创建一个StringBuilder对象sb，用于构建一个排列的字符串表示。
            for (String s : array) {
                //使用增强型for循环遍历数组array，将数组中的元素逐个添加到StringBuilder对象sb中，以构建排列的字符串表示。
                sb.append(s);
            }
            result.add(sb.toString());
            //将构建好的排列字符串添加到结果列表result中，以便稍后输出。
        } else {
            // 如果当前递归深度index不等于数组的长度，表示还需要继续生成排列，进入else分支。
            for (int i = index; i < array.length; i++) {//这是一个for循环，它从当前索引index开始遍历数组的剩余部分。
               //调用swap方法，将当前索引index和循环索引i位置的元素交换，以固定当前位置的元素，然后进入递归。
                swap(array, index, i);
                //递归调用permute方法，将当前位置固定后，递归生成剩余元素的排列，递归深度增加1。
                permute(array, result, index + 1);
                //在递归返回后，需要恢复原数组，以便下一次循环，这里再次调用swap方法，将之前交换的元素恢复到原来的位置。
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
