import java.util.*;
import java.util.stream.Collectors;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:27
 */
public class FloydWarshall {
    public static void main(String[] args) {
        //初始化一个有向图
        Vertex v1 = new Vertex("v1");
        Vertex v2 = new Vertex("v2");
        Vertex v3 = new Vertex("v3");
        Vertex v4 = new Vertex("v4");
        //连接各个顶点
        v1.edges = List.of(new Edge(v3, -2));
        v2.edges = List.of(new Edge(v3, 3), new Edge(v1, 4));
        v3.edges = List.of(new Edge(v4, 2));
        v4.edges = List.of(new Edge(v2, -1));
        //创建顶点集合
        List<Vertex> graph = List.of(v1, v2, v3, v4);
        floydWarshall(graph);
    }

    /*
     * 方法作用：多源求最短路径长度
     * 参数：图的顶点的集合
     * return：无
     * 方法实现：
     * ---首先，使用图中顶点的个数创建一个size * size的矩阵，并初始化为0，表示各个顶点之间的距离
     * ---然后，第一层循环行拿出行顶点，第二层循环列，拿出列顶点，并将行顶点的边所连接的顶点的名字作为键
     * ---边的权重作为值，收集到map集合中，方便下面如果行顶点和列顶点不一致的时候，赋予对应位置的值
     * ---接下来，判断行顶点和列顶点是否一致，不一致则通过上述收集的map集合将对应的权重赋予到相应的位置
     * ---如果一致，则相应位置表示的距离就是0，当然如果不连通那么赋予无穷大
     * ---!!!下面是最重要的步骤:以图中顶点的个数作为循环的次数，并依次作为借助的顶点，
     * ---将i代表的行顶点，借助k循环的次数，到达j代表的列顶点的距离，与i行顶点直接到达j列顶点的距离做比较
     * ---如果小于，那么就更新i行顶点到达j列顶点的距离，否则不更新
     * ---(要注意：如果i行顶点到借助点的距离或者列顶点到借助点的距离为无穷大，那么说明，i行顶点不能借助k到达j列顶点的位置)
     * ---那么不做更新
     * =================================================================================================
     * */
    public static void floydWarshall(List<Vertex> graph) {
        int size = graph.size();//顶点的个数
        int[][] dist = new int[size][size];//初始化dist数组
        Vertex[][] prev = new Vertex[size][size];//每个顶点所走最短路径所经过的最后一个顶点的名字
        for (int i = 0; i < size; i++) {
            Vertex v = graph.get(i);//行顶点
            //收集map集合
            Map<Vertex, Integer> map = v.edges.stream().collect(Collectors.toMap(e -> e.linked, e -> e.weight));
            for (int j = 0; j < size; j++) {
                Vertex u = graph.get(j);//列顶点
                if (u == v) {
                    //如果行顶点==列顶点，那么就对应位置赋予0
                    dist[i][j] = 0;
                } else {
                    //否则，就赋予对应的权重或者无穷大
                    dist[i][j] = map.getOrDefault(u, Integer.MAX_VALUE);
                    //这里说明是连通的，那么就更新一下最后的顶点的名字
                    prev[i][j] = map.get(u) != null ? v : null;//如果i和j是连通的那么就将i行顶点作为j列顶点的前置顶点
                }
            }

        }
        print2(prev);
        //以顶点的个数作为循环的总次数
        for (int i = 0; i < size; i++) {
            //第一层行顶点循环
            for (int j = 0; j < size; j++) {
                //第二层列顶点循环
                for (int k = 0; k < size; k++) {
                    if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE && dist[i][j] > dist[i][k] + dist[k][j]) {
                        //此时更新ij顶点的距离
                        dist[i][j] = dist[i][k] + dist[k][j];
                        prev[i][j] = prev[k][j];
                    }
                }
            }
            print2(prev);
        }
        // print(dist);
        //print2(prev);
    }

    /*
     * 方法作用：打印出二维表格
     * =========================================================================================================
     * */
    public static void print(int[][] dist) {
        System.out.println("-------------------");
        for (int[] row : dist) {
            System.out.println(Arrays.stream(row).boxed()
                    .map(x -> x == Integer.MAX_VALUE ? "∞" : String.valueOf(x))
                    .map(s -> String.format("%2s", s))
                    .collect(Collectors.joining(",", "[", "]")));
        }
    }

    public static void print2(Vertex[][] prev) {
        System.out.println("-------------------");
        for (Vertex[] row : prev) {
            System.out.println(
                    Arrays.stream(row).map(
                            s -> s == null ? null : s.name).map(
                            s -> String.format("%2s", s)
                    ).collect(
                            Collectors.joining(",", "[", "]")));
        }
    }

}
