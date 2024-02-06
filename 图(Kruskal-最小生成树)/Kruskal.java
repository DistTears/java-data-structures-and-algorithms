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
 * 克库斯卡尔算法的思想：
 * ---首先，将所有的顶点单独打乱，并给予不同的颜色(编号)，并将其所有的边长按照权重从小到大的排列
 * ---然后，从最小的边开始遍历，如果这条边的两个顶点颜色不同，则将这条边加入到最小生成树中，并将两个顶点的颜色进行合并，
 * ---如果这条边的两个顶点颜色相同，则不将这条边加入到最小生成树中
 * ---最后，将所有的顶点按照所找的边连接起来，就实现了最小生成树
 * =================================================================================================
 * */
public class Kruskal {
    public static void main(String[] args) {
        //初始化一个有向图
        Vertex v1 = new Vertex("v1");
        Vertex v2 = new Vertex("v2");
        Vertex v3 = new Vertex("v3");
        Vertex v4 = new Vertex("v4");
        Vertex v5 = new Vertex("v5");
        Vertex v6 = new Vertex("v6");
        Vertex v7 = new Vertex("v7");
        List<Vertex> vertices = List.of(v1, v2, v3, v4, v5, v6, v7);//顶点集合
        //创建一个优先级队列，将所有的边放入其中
        PriorityQueue<Edge> queue = new PriorityQueue<>(List.of(
                new Edge(vertices, 0, 1, 2),
                new Edge(vertices, 0, 2, 4),
                new Edge(vertices, 0, 3, 1),
                new Edge(vertices, 1, 3, 3),
                new Edge(vertices, 1, 4, 10),
                new Edge(vertices, 2, 3, 2),
                new Edge(vertices, 2, 5, 5),
                new Edge(vertices, 3, 4, 7),
                new Edge(vertices, 3, 5, 8),
                new Edge(vertices, 3, 6, 4),
                new Edge(vertices, 4, 6, 6),
                new Edge(vertices, 5, 6, 1)
        ));
        List<Edge> list = kruskal(vertices.size(), queue);
        for (Edge edge : list) {
            System.out.println(edge);
        }
    }


    /*
     * 方法作用：克鲁斯卡尔算法实现最小生成树
     * 参数1：图中顶点的个数
     * 参数2：存放边的优先级队列
     * return：返回一个集合，该集合存储的最小生成树的边
     * 方法实现：
     * ---首先，创建一个集合，用于存放生成最小生成树的时候的树的所有的边
     * ---然后，以最小生成树的边为顶点的个数-1为循环条件，当找到边的个数满足顶点个数-1，则退出循环，否则执行以下操作
     * ---1.提取出队列首部的边，并使用(并查集)判断该边的两个顶点是否已经连通
     * ---2.如果两个顶点已经连通，则不执行任何操作，否则将该边添加到集合中，并连通该边的两个顶点
     * ========================================================================
     * */
    private static List<Edge> kruskal(int size, PriorityQueue<Edge> queue) {
        List<Edge> list = new ArrayList<>();//存储最小生成树的边
        DisjointSet set = new DisjointSet(size);//并查集
        //以找到的边的个数 == 顶点的个数size-1为循环条件
        while (list.size() < size - 1) {
            Edge poll = queue.poll();//提取队首元素， 也就是权重最小的那个边
            //判断两个顶点是否连通
            int i = set.find(poll.start);
            int j = set.find(poll.end);
            if (i != j) {
                //如果i==j那么说明不连通
                list.add(poll);//将该边添加到集合中
                set.union(i, j);//将两个顶点连通
            }
        }
        return list;
    }
}
