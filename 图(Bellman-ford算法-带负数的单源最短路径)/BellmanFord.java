import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:27
 */
/*
 * BellmanFord算法解决单源最短路径问题 - 能够处理当边的权重为负数的时候的单源最短路径
 * ======================================================================================
 * BellmanFord算法的步骤：
 * 1.首先，将初始顶点的距离赋予为0，其余顶点的距离赋予为无穷大
 * 2.然后，两层循环，先遍历所有的顶点，再通过顶点遍历所有的边，并保留每条边的起始顶点和终止顶点
 * 3.其次，使用起始顶点的距离+边的权重与终点顶点做出比较，如果终点顶点的距离大于起始顶点的距离+边的权重，则更新终点顶点的距离
 * 4.以顶点的个数-1为循环的次数循环遍历2，3两步即可
 * 5.要注意，在更新终点顶点的距离后，要记录顶点的前一个顶点
 * ======================================================================================
 * BellmanFord算法的复杂度：
 *  O(V*E)
 * ======================================================================================
 * */
public class BellmanFord {
    public static void main(String[] args) {
        //初始化一个有向图
        Vertex v1 = new Vertex("v1");
        Vertex v2 = new Vertex("v2");
        Vertex v3 = new Vertex("v3");
        Vertex v4 = new Vertex("v4");
        //连接各个顶点
        v1.edges = List.of(new Edge(v2, 2), new Edge(v3, 1));
        v2.edges = List.of(new Edge(v3, -2));
        v3.edges = List.of(new Edge(v4, 1));
        v4.edges = List.of();
        //创建顶点集合
        List<Vertex> graph = List.of(v1, v2, v3, v4);
        //调用BellmanFord算法
        bellmanFord(graph, v1);
        //查看v1顶点到其他顶点的最小距离
        for (Vertex v : graph) {
            System.out.println(v.name + " " + v.dist + " " + (v.prev != null ? v.prev.name : null));
        }
    }

    /*
     * 方法作用：调用bellmanFord算法求出v1顶点到各个顶点的最短路径
     * 参数1：顶点集合
     * 参数2：起始顶点
     * return：无
     * 方法实现：bellmanFord算法思想
     * ==================================================================================
     * */
    private static void bellmanFord(List<Vertex> graph, Vertex v1) {
        //初始化起始顶点的距离为0
        v1.dist = 0;
        //记录图中顶点的个数
        int size = graph.size();
        //以顶点个数-1为循环次数
        for (int i = 0; i < size - 1; i++) {
            //第一层循环所有顶点，并记录起始顶点为s
            for (Vertex s : graph) {
                //第二层循环起始顶点的边，记录终点顶点e
                for (Edge edge : s.edges) {
                    Vertex e = edge.linked;
                    //开始判断起始顶点的距离+边的权重是否小于终点顶点的距离
                    if (s.dist != Integer.MAX_VALUE && s.dist + edge.weight < e.dist) {
                        //小于的话，那么就更新终点顶点的距离
                        e.dist = s.dist + edge.weight;
                        //更新终点顶点的上一个顶点为起始顶点
                        e.prev = s;
                    }
                }
            }
        }
    }
}
