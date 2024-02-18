import java.util.Arrays;
import java.util.Comparator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-18
 * Time: 9:14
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
        Item[] items = new Item[4];
        items[0] = new Item("黄金", 4, 160);
        items[1] = new Item("红宝石", 8, 4000);
        items[2] = new Item("白银", 5, 108);
        items[3] = new Item("钻石", 1, 1000000);


        double maxValue = getMaxValue(items, 10);
        System.out.println("最大价值为：" + maxValue);
    }

    /*
     * 方法作用：动态规划实现0-1背包问题
     * 参数1：表示物品的数组
     * 参数2：表示背包的最大承重
     * return：返回搭配后的最大价值
     * 方法实现：
     * ---动态规划的步骤1：将一个大问题分解为几个小问题：
     * ---我们可以不直接的去看10g能装什么物品，我们从0g~10g一点一点的过渡
     * ---10g可以装什么物品，可以先看0g可以装什么物品，然后1g可以装什么物品，然后2g可以装什么物品，然后3g可以装什么物品，然后4g可以装什么物品，然后5g可以装什么物品，然后6g可以装什么物品，然后7g可以装什么物品，然后8g可以装什么物品，然后9g可以装什么物品，然后10g可以装什么物品
     * ---动态规划的步骤2：使用一个缓存数组，缓存数据：
     * ---我们将0g~10g能装什么物品，存放在一个缓存数组中，根据0g能存的求出1g能存的，最后得出10g能存的
     * ========================================================================================
     * */
    private static double getMaxValue(Item[] items, int total) {
        int[][] dp = new int[items.length][total + 1];//创建一个物品行数，重量+1为列数的二维数组
        for (int j = 0; j < total + 1; j++) {
            //给二维数组的第一个初始化，全部装黄金，能装下赋值价值，不能装下赋值0
            if (j >= items[0].weight) {
                //能装得下
                dp[0][j] = items[0].value;
            } else {
                //不能装的下
                dp[0][j] = 0;
            }
        }
        print(dp);
        //从第二行开始加入其他物品，并根据价值的大小进行替换或合并
        for (int i = 1; i < items.length; i++) {
            for (int j = 0; j < total + 1; j++) {
                Item item = items[i];//物品
                if (j > item.weight) {
                    //装得下
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - item.weight] + item.value);
                } else {
                    //装不下
                    dp[i][j] = dp[i - 1][j];
                }

            }

        }
        print(dp);
        return dp[items.length - 1][total];//最终就是最大的价值
    }

    private static void print(int[][] dp) {
        System.out.println("===============================================================");
        for (int[] ints : dp) {
            for (int anInt : ints) {
                System.out.print(anInt + "\t\t\t\t\t\t");
            }
            System.out.println();
        }
    }

}

