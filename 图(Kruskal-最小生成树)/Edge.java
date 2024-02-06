import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:13
 */
/*
 * 类的作用：克鲁斯卡尔算法中表示图中边或者弧的类
 * 属性：
 * 1.顶点的一个集合
 * 2.边的起始顶点索引
 * 3.边的终止顶点索引
 * 4.边的权重
 * 方法：
 * 1.能够赋予边所连接的顶点和权重的构造方法
 * 2.能够初始化该边所连接的顶点和权重为1的构造方法
 =====================================================================
 * */
public class Edge implements Comparable<Edge> {
    List<Vertex> list = new ArrayList<>();
    int start;//边的起始顶点
    int end;//边的终止顶点
    int weight;//边的权重

    //赋予边所连接的顶点和权重的构造方法
    public Edge(int start, int end, int weight) {
        this.start = start;
        this.end = end;
        this.weight = weight;
    }

    public Edge(List<Vertex> list, int start, int end, int weight) {
        this.list = list;
        this.start = start;
        this.end = end;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge o) {//按照边的权重，从小到大排列
        return Integer.compare(this.weight, o.weight);
    }

    @Override
    public String toString() {
        return list.get(start).name + " <-> " + list.get(end).name + " " + weight;
    }
}
