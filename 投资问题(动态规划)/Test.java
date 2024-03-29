/**
* Created with IntelliJ IDEA.
* Description:
* User: 陈磊
* Date: 2024-03-29
* Time: 18:18
*/public class Test {
    public static void main(String[] args) {
        int m = 5;
        int n = 4;
        int[][] f = new int[5][6];
        f[1][1] = 11;f[1][2] = 12;f[1][3] = 13;f[1][4] = 14;f[1][5] = 15;
        f[2][1] = 0;f[2][2] = 5;f[2][3] = 10; f[2][4] = 15;f[2][5] = 20;
        f[3][1] = 2; f[3][2] = 10; f[3][3] = 30; f[3][4] = 32; f[3][5] = 40;
        f[4][1] = 20; f[4][2] = 21; f[4][3] = 22;f[4][4] = 23; f[4][5] = 24;
        int[][] F = new int[5][6]; //F[k][x] 表示 将x万元钱分配到前k个项目取得的最大收益
        int[][] x = new int[5][6]; //用来储存当F[k][x]取得最大值时, 第k个项目被投资了多少万元钱
        for (int i = 1; i <= 5; i++)
        {
            F[1][i] = f[1][i]; //当把i万元前全部分配给第一个项目的时候，取得最大的收益就是对应的收益函数f
            x[1][i] = i;       //因为只有一个项目，全部投！
        }
        for (int i = 2; i <= 4; i++) //枚举分配前两个项目、前三个，前四个
        {
            for (int j = 1; j <= 5; j++) //枚举投资1万元，2万云……
            {
                int _max = 0;
                for (int k = 0; k <= j; k++)
                {
                    if (f[i][k] + F[i - 1][j - k] > _max)
                    {
                        _max = f[i][k] + F[i - 1][j - k]; //更新当前情况的最大收益
                        x[i][j] = k;                      //记录下当用j万元钱给前i个项目投资时，第i个项目被投资的钱数k
                    }
                }
                F[i][j] = _max;
            }
        }
        System.out.println("最大收益额为" +F[4][5]);
        int money = 5;
        for (int i = 4; i >= 1; i--) //解的追溯
        {
            System.out.println("第"+ i + "个项目投资" + x[i][money] + "万元");
            money -= x[i][money];
        }
    }
}
