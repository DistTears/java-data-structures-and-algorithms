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
 * 迪克斯特拉算法 - Dijkstra算法 - 单源最短路径算法
 * ===========================================================================================
 * 迪克斯特拉算法的步骤：
 * 1.为所有顶点标记为未访问，创建一个未访问顶点的集合
 * 2.为每个顶点分配一个临时距离值
 * ---1.对于我们的初始顶点，将其设置为零
 * ---2.对于所有其他顶点，将其设置为无穷大
 * 3.每次选择最小临时距离的未访问的顶点，作为新的当前顶点
 * 4.对于当前顶点，遍历其所有未访问的邻居，并更新它们的临时距离为最小
 * ---1.例如，1->6的距离是14，而1->3->6的距离是11，这时将距离更新为11
 * ---2.否则，将保留上次距离值
 * 5.当前顶点的邻居处理完成后，把它从未访问集合中删除
 * ==========================================================================
 * 迪克斯特拉算法优化的步骤：
   1.创建一个优先级队列，将所有顶点都放入队列中(队列大小会自动达到边的数量)
   2.为每个顶点分配一个临时距离值
   ---1.对于我们的初始顶点，将其设置为零
   ---2.对于所有其他顶点，将其设置为无穷大
   3.每次选择最小临时距离的未访问的顶点，作为新的当前顶点
   4.对于当前顶点，遍历其所有未访问的邻居，并更新它们的临时距离为最小，若距离更新则需重新加入队列
   ---1.例如，1->6的距离是14，而1->3->6的距离是11，这时将距离更新为11
   ---2.否则，将保留上次距离值
   5.当前顶点的邻居处理完成后，把它从队列中删除
 * ==========================================================================
 * 迪克斯特拉算法计算单源最短路径的缺点： - 无法计算当边的权重为负数时候的最短路径
 * ========================================================================
 * */
public class Dijkstra {
    public static void main(String[] args) {
        //初始化一个有向图
        Vertex v1 = new Vertex("v1");
        Vertex v2 = new Vertex("v2");
        Vertex v3 = new Vertex("v3");
        Vertex v4 = new Vertex("v4");
        Vertex v5 = new Vertex("v5");
        Vertex v6 = new Vertex("v6");
        //连接各个顶点
        v1.edges = List.of(
                new Edge(v3, 9),
                new Edge(v2, 7),
                new Edge(v6, 14)
        );
        v2.edges = List.of(
                new Edge(v4, 15)
        );
        v3.edges = List.of(
                new Edge(v4, 11),
                new Edge(v6, 2)
        );
        v4.edges = List.of(
                new Edge(v5, 6)
        );
        v5.edges = List.of();
        v6.edges = List.of(
                new Edge(v5, 9)
        );
        List<Vertex> graph = List.of(v1, v2, v3, v4, v5, v6);//表示整个图的顶点集合
        dijkstra(graph, v1);
    }

    /*
    * 方法作用：实现迪克斯特拉算法
    * 参数1：表示整个图的顶点集合
    * 参数2：表示起始顶点
    * return：无
    * 方法实现：
    * 迪克斯特拉算法的步骤：
      1.为所有顶点标记为未访问，创建一个未访问顶点的集合
      2.为每个顶点分配一个临时距离值
      ---1.对于我们的初始顶点，将其设置为零
      ---2.对于所有其他顶点，将其设置为无穷大
      3.每次选择最小临时距离的未访问的顶点，作为新的当前顶点
      4.对于当前顶点，遍历其所有未访问的邻居，并更新它们的临时距离为最小
      ---1.例如，1->6的距离是14，而1->3->6的距离是11，这时将距离更新为11
      ---2.否则，将保留上次距离值
      5.当前顶点的邻居处理完成后，把它从未访问集合中删除
      * ==============================================================================
    * */
    public static void dijkstra(List<Vertex> graph, Vertex v1) {
        ArrayList<Vertex> list = new ArrayList<>(graph);//将所有的顶点放入一个集合
        //  PriorityQueue<Vertex> queue = new PriorityQueue<>(Comparator.comparingInt(v -> v.dist)); - 优先队列优化
       /* for (Vertex v : graph) {
            queue.offer(v);
        }*///优先级队列优化 - 将所有顶点按照距离小顶堆的方式加入到队列中
        v1.dist = 0;//设置起始顶点的距离为0
        /*
         while (!queue.isEmpty()) {//优先级队列优化
            //以集合非空为循环条件，开始执行操作
            //每次选择最小临时距离的未访问的顶点，作为新的当前顶点(由于起始除了初始顶点外都是最大值，所以开始就是初始顶点)
            Vertex curr = chooseMinDistVertex(queue);
            //更新当前顶点邻居距离
            updateNeighborDist(curr, queue);
            //该顶点已被访问，从集合中删除该顶点
            list.remove(curr);

        }
        * */
        while (!list.isEmpty()) {
            //以集合非空为循环条件，开始执行操作
            //每次选择最小临时距离的未访问的顶点，作为新的当前顶点(由于起始除了初始顶点外都是最大值，所以开始就是初始顶点)
            Vertex curr = chooseMinDistVertex(list);
            //更新当前顶点邻居距离
            updateNeighborDist(curr, list);
            //该顶点已被访问，从集合中删除该顶点
            list.remove(curr);

        }
        //查看各个顶点位于起始顶点的距离
        for (Vertex vertex : graph) {
            System.out.println(vertex.name + " " + vertex.dist + " " + (vertex.prev != null ? vertex.prev.name : null));
        }
    }

    /*
     * 方法作用：更新当前顶点邻居距离
     * 参数1：表示当前顶点
     * 参数2：表示顶点集合
     * return：无
     * 方法实现：
     * ---遍历当前顶点的邻居，并判断该邻居是否被访问过
     * ---如果未被访问过，并且此时顶点该该邻居的距离比邻居的距离小
     * ---那么就更新该邻居的距离
     * ===========================================================
     * */
    private static void updateNeighborDist(Vertex curr, ArrayList<Vertex> list) {
        for (Edge edge : curr.edges) {
            Vertex n = edge.linked;
            if (list.contains(n)) {
                int dist = curr.dist + edge.weight;
                if (dist < n.dist) {
                    n.dist = dist;
                    n.prev = curr;//保留其前驱节点，以便观察最短路径的详细情况
                    //优先级队列优化
                    //queue.offer(n);
                }
            }
        }
    }

    /*
     * 方法作用：在途中找到最小临时距离的未访问的顶点，作为新的当前顶点
     * 参数1：表示未访问顶点的集合
     * return:表示最小临时距离的未访问的顶点
     * 方法实现：
     * ---以集合中第一个元素为起始顶点，遍历整个集合，找到最小距离的顶点
     * ---然后返回该顶点
     * ================================================================================
     * */
    private static Vertex chooseMinDistVertex(ArrayList<Vertex> list) {
        Vertex min = list.get(0);//起始点
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).dist < min.dist) {
                min = list.get(i);//找到了就更新最小距离顶点
            }
        }
        return min;//最后返回该顶点
    }
}
