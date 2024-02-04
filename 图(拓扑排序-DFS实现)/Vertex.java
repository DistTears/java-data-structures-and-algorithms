import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-04
 * Time: 14:11
 */
/*
 * 类的作用：顶点类
 * 属性：
 * 1.顶点的编号(名字)
 * 2.顶点所拼接的链表
 * 3.判断该顶点是否被访问过
 * 方法：
 * 1.具有能够赋予顶点名字的构造方法
 * 2.能够获取顶点名字的成员方法
 * =============================================================================================
 * */
public class Vertex {
    String name;//顶点的编号/名字
    List<Edge> edges;//顶点所拼接的链表
    boolean visited;//是否被访问过

    int inDegree;//顶点入度的个数
    int status;//0表示未被访问 1表示访问中(用于检测环) 2表示访问过 - 该属性主要用于DFS实现拓扑排序

    public Vertex(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }
}
