import java.util.Arrays;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-17
 * Time: 10:41
 */
/*
 * 动态规划实现 - Bellman-Ford算法求最短路径
 * ==========================================================================
 * */
public class BellmanFord {
    /*
     * 类的作用：表示图中的边
     * 类的属性：
     * 1.边的起始顶点
     * 2.边的结束顶点
     * 3.边的权重
     * 4.顶点的名字
     * 类的方法：
     * 1.三个属性的构造方法
     * */
    static class Edge {
        int from;//起始顶点
        int to;//结束顶点
        int weight;//权重

        public Edge(int start, int end, int weight) {
            this.from = start;
            this.to = end;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        //创建6个图的顶点，并将其添加入集合当中
        List<Edge> edges = List.of(
                new Edge(1, 2, 7),
                new Edge(1, 3, 9),
                new Edge(1, 6, 14),
                new Edge(2, 4, 15),
                new Edge(4, 5, 6),
                new Edge(3, 4, 11),
                new Edge(3, 6, 2),
                new Edge(6, 5, 9)
        );
        int[] dp = new int[7];//各个顶点表示的距离
        dp[1] = 0;//起始顶点距离为0
        for (int i = 2; i < 7; i++) {
            dp[i] = Integer.MAX_VALUE;//初始化距离为无穷大
        }
        //以顶点的个数-1作为循环条件
        for (int i = 0; i < 5; i++) {
            //不停的遍历各个边长，更新其顶点的距离
            for (Edge edge : edges) {
                //如果·其边的结束顶点不为无穷大，那么就根据其公式更新其结束顶点的距离
                if (dp[edge.from] != Integer.MAX_VALUE) {
                    dp[edge.to] = Integer.min(dp[edge.to], dp[edge.from] + edge.weight);
                }
            }
        }
        System.out.println(Arrays.toString(dp));
    }
}
