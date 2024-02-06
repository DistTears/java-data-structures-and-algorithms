/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:13
 */
/*
 * 类的作用：表示图中边或者弧的类
 * 属性：
 * 1.连接该边的顶点
 * 2.该边所表示的权重
 * 方法：
 * 1.能够赋予边所连接的顶点和权重的构造方法
 * 2.能够初始化该边所连接的顶点和权重为1的构造方法
 =====================================================================
 * */
public class Edge {
    Vertex linked;//连接该边的顶点
    int weight;//该边所表示的权重

    public Edge(Vertex linked) {
        this(linked, 1);
    }

    public Edge(Vertex linked, int weight) {
        this.linked = linked;
        this.weight = weight;
    }
}
