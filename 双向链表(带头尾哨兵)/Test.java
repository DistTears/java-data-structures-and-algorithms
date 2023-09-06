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
        //插入节点
        link.insert(4, 4);
        link.insert(0, 5);
        //打印链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //删除节点
        link.remove(4);
        link.remove(0);
        //打印链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //删除尾节点
        link.removeLast();
        link.removeLast();
        //打印链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //添加尾节点
        link.addLast(66);
        link.addLast(88);
        //打印链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
    }
}
