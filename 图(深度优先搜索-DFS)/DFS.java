import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:27
 */
public class DFS {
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
        //   dfs(v1);
        System.out.println();
        dfs2(v1);
    }

    /*
     * 方法作用：递归实现深度优先搜索DFS
     * 参数1：图中的任意一个没有被遍历过的顶点
     * return：无
     * 方法实现：
     * ---从当前给定的顶点出发，打印出该顶点，并将该顶点设置为已被遍历
     * ---然后，遍历该顶点所连接的其他顶点，判断是否被遍历过，如果没有被遍历，那么就递归处理该节点
     * ====================================================================================
     * */
    public static void dfs(Vertex v) {
        v.visited = true;//首先将该顶点视为访问过
        System.out.print(v.name + " ");//然后打印出该顶点
        for (Edge edge : v.edges) {
            //开始遍历该节点所连接的其他节点
            if (!edge.linked.visited) {
                //如果没有被访问过，那么就递归进行处理
                dfs(edge.linked);

            }
        }
    }

    /*
     * 方法作用：非递归实现深度优先搜索DFS
     * 参数：图中任意一个非访问过的顶点
     * return：无
     * 方法实现：
     * ---首先，创建一个栈空间，并将当前给定的节点压入栈中
     * ---然后，以该栈空间不为空作为循环条件，将栈顶元素出栈，并打印出该顶点，设置该顶点为已被访问
     * ---其次，循环遍历当前顶点连接的其他顶点，判断是否被访问过，如果没有被访问过，那么就将该顶点压入栈中
     * =======================================================================================
     * */
    public static void dfs2(Vertex v) {
        LinkedList<Vertex> stack = new LinkedList<>();//创建栈空间
        stack.push(v);//将给定的顶点压入栈中
        while (!stack.isEmpty()) {
            //以栈为非空作为循环条件
            Vertex pop = stack.pop();//提取栈顶元素
            System.out.println(pop.name + " ");//并打印出栈顶元素
            pop.visited = true;//设置该栈顶元素已被访问
            for (Edge edge : pop.edges) {
                //开始循环遍历与栈顶顶点有连接的顶点
                if (!edge.linked.visited) {
                    //如果当前节点没被访问过，那么就压入栈中
                    stack.push(edge.linked);
                }
            }
        }
    }
}
