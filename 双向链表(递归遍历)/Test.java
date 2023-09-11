/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-06
 * Time: 23:16
 */
public class Test {
    public static void main(String[] args) {
        //创建链表对象
        DoublyLink link = new DoublyLink();
        //添加头节点
        link.addFirst(0);
        link.addFirst(1);
        link.addFirst(2);
        link.addFirst(3);
        //递归遍历
        link.loop();
    }
}
