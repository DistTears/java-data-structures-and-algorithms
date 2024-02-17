import java.util.Arrays;
import java.util.Comparator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-17
 * Time: 9:32
 */
/*
 * 分数背包问题的简述：
 * 1.n个物体都是液体，有重量和价值
 * 2.现在你要取走10升的液体
 * 3.每次可以不拿，或拿走一部分，问最高价值是多少
 *
 * 编号 重量 价值
 * 0    4   24    水
 * 1    8   160   牛奶
 * 2    2   4000  五粮液
 * 3    6   108   可乐
 * 4    1   4000  茅台
 *
 * 简化起见，给出的数据都是能够整除的
 * ======================================================================
 * 分数背包问题的贪心思想：
 * ---首先，我们将给定的物品数组按照其价值由大到小进行排列，并定义最大价值max属性
 * ---然后，遍历整个物品数组，记录每个物品的重量
 * ---如果，所剩重量大于当前物品的重量，那么就将此物品的所有价值添加到max属性，并更新所剩重量
 * ---否则，说明所生重量小于当前物品重量可以一次性拿完，我们将该物品的单位价值添加入max属性，并退出循环
 * ============================================================================================
 * */
public class FractionalKnapsackProblem {
    /*
     * 类的作用：物品类
     * 类的属性：
     * 1.物品的名字
     * 2.物品的重量
     * 3.物品的总价值
     * 类的方法：
     * 1.三个属性的构造方法
     * 2.获取物品单位价值的get方法
     *
     * */
    static class Item {
        String name;//物品名字
        int weight;//物品重量
        int value;//物品价值

        public Item(String name, int weight, int value) {
            this.name = name;
            this.weight = weight;
            this.value = value;
        }

        public double getUnitValue() {
            return (double) value / weight;
        }
    }

    public static void main(String[] args) {
        Item[] items = new Item[5];
        items[0] = new Item("水", 4, 24);
        items[1] = new Item("牛奶", 8, 160);
        items[2] = new Item("五粮液", 2, 4000);
        items[3] = new Item("可乐", 6, 108);
        items[4] = new Item("茅台", 1, 4000);
        double maxValue = getMaxValue(items, 10);
        System.out.println("最大价值为：" + maxValue);
    }

    /*
     * 方法作用：贪心算法求界分数背包问题
     * 参数1：物品数组
     * 参数2：要求取得的最大重量
     * return:返回最后得到的最大价值
     * 方法实现：
     *---首先，我们将给定的物品数组按照其价值由大到小进行排列，并定义最大价值max属性
      ---然后，遍历整个物品数组，记录每个物品的重量
      ---如果，所剩重量大于当前物品的重量，那么就将此物品的所有价值添加到max属性，并更新所剩重量
      ---否则，说明所生重量小于当前物品重量可以一次性拿完，我们将该物品的单位价值添加入max属性，并退出循环
      * =====================================================================================
     * */
    private static double getMaxValue(Item[] items, int maxWeight) {
        //1.将物品数组进行排序 - 从大到小
        Arrays.sort(items, Comparator.comparingDouble(Item::getUnitValue).reversed());
        double max = 0;
        //2.然后开始遍历此物品数组
        for (Item item : items) {
            //3.记录此时物品的重量
            int weight = item.weight;
            //4.如果，剩余索取大于等于当前物品重量
            if (maxWeight >= weight) {
                //5.更新max最大价值，更新索取
                max += item.value;
                maxWeight -= weight;
            } else {
                //5.否则，取单位价值及其剩余
                max += item.getUnitValue() * maxWeight;
            }
        }
        return max;
    }
}

