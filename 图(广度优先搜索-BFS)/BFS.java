import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:27
 */
public class BFS {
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
        bfs(v1);
    }

    /*
     * 方法作用：非递归实现广度优先搜索
     * 参数：图中任意一个未被访问过的顶点
     * return：无
     * 方法实现：
     * ---首先，创建一个队列空间，并将给定的顶点入队
     * ---然后，以队列空间为非空作为循环条件，将队尾元素出队，并将该元素设置为已被访问，打印出该队尾顶点
     * ---其次，遍历该队尾顶点所连接的其他顶点，并判断如果该顶点未被访问，那么就将该顶点入队
     * 注意事项：
     * ---必须要在顶点入队后就把元素设置为已被访问，否则就会会出现同一个顶点多次入队的现象
     * ==================================================================================
     * */
    public static void bfs(Vertex v) {
        LinkedList<Vertex> queue = new LinkedList<>();//创建队列空间
        queue.offer(v);//将给定的顶点入队
        v.visited = true;
        while (!queue.isEmpty()) {//以队列空间为非空作为循环条件
            Vertex pop = queue.pop();
            System.out.print(pop.name + " ");
            for (Edge edge : pop.edges) {
                if (!edge.linked.visited) {
                    queue.offer(edge.linked);
                    edge.linked.visited = true;
                }
            }
        }

    }
}
