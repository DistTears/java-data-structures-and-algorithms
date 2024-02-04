import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:27
 */
public class TopologicalSort {
    public static void main(String[] args) {
        topologicalSort();
    }

    /*
     * 方法作用：非递归实现拓扑排序
     * 参数：无
     * return：无
     * 方法实现：
     * ---首先，遍历所有的顶点，初始化所有顶点的入度，并统计将入度为0的顶点入队
     * ---然后，以队列为非空作为循环的条件，将队尾顶点出队，并将队尾顶点打印出来，并且还要将
     * ---与其有连接的其他顶点的入度-1，
     * ---其次，对与其有连接的其他顶点的入度进行判断，如果入度为0，那么就将该顶点入队
     * =======================================================================
     * */
    public static void topologicalSort() {
        //初始化一个有向图
        Vertex v1 = new Vertex("网页基础");
        Vertex v2 = new Vertex("JAVA基础");
        Vertex v3 = new Vertex("JAVAWEB");
        Vertex v4 = new Vertex("数据库");
        Vertex v5 = new Vertex("spring框架");
        Vertex v6 = new Vertex("微服务框架");
        Vertex v7 = new Vertex("实战项目");
        //连接各个顶点
        v1.edges = List.of(
                new Edge(v3)
        );
        v2.edges = List.of(
                new Edge(v3)
        );
        v3.edges = List.of(
                new Edge(v5)
        );
        v4.edges = List.of(
                new Edge(v5)
        );
        v5.edges = List.of(new Edge(v6));
        v6.edges = List.of(new Edge(v7));
        v7.edges = List.of();
        //===================================================================================
        List<Vertex> vertexList = List.of(v1, v2, v3, v4, v5, v6, v7);
        //初始化各个顶点的入度
        for (Vertex vertex : vertexList) {
            for (Edge edge : vertex.edges) {
                edge.linked.inDegree++;
            }
        }
        for (Vertex vertex : vertexList) {
            System.out.println(vertex.name + " " + vertex.inDegree);
        }
        //初始化队列空间
        LinkedList<Vertex> queue = new LinkedList<>();
        //将入度为0的顶点入队
        for (Vertex vertex : vertexList) {
            if (vertex.inDegree == 0) {
                queue.offer(vertex);
            }
        }
        //以队列空间非空作为循环条件
        while (!queue.isEmpty()) {
            Vertex pop = queue.pop();//队尾顶点出队
            System.out.print(pop.name + " ");//打印
            //循环遍历与该顶点有连接的顶点
            for (Edge edge : pop.edges) {
                //让顶点入度-1
                edge.linked.inDegree--;
                //开始判断，如果该顶点入度为0了，那么入队
                if (edge.linked.inDegree == 0) {
                    queue.offer(edge.linked);
                }
            }
        }
    }
}
