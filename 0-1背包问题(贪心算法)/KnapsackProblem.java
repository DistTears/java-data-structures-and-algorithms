import java.util.Arrays;
import java.util.Comparator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-17
 * Time: 9:59
 */
/*
 * 0-1背包问题的简述： - 该问题用贪心算法无法解决该问题 - 用到动态规划
 * 1.n个物体都是固体，有重量和价值
 * 2.现在你要取走不超过10g的固体
 * 3.每次可以不拿，或拿走全部，问最高价值是多少
 *
 * 编号 重量 价值
 * 0    1   24    钻石
 * 1    4   160   黄金
 * 2    8   4000  红宝石
 * 3    5   108   白银
 * ======================================================================
 */
public class KnapsackProblem {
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
        items[0] = new Item("钻石", 1, 24);
        items[1] = new Item("黄金", 4, 160);
        items[2] = new Item("红宝石", 8, 4000);
        items[3] = new Item("白银", 5, 108);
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
            }
        }
        return max;
    }
}
