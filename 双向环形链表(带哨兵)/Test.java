/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-09
 * Time: 17:48
 */
public class Test {
    public static void main(String[] args) {
        DoubCirculLink link = new DoubCirculLink();
        //添加首元节点
        link.addFirst(3);
        link.addFirst(2);
        link.addFirst(1);
        link.addFirst(0);
        //遍历链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //添加尾节点
        link.addLast(4);
        //遍历链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //插入节点
        link.insert(2, 4);
        //遍历链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
        //删除节点的方法
        link.remove(3);
        //遍历链表
        for (Integer integer : link) {
            System.out.print(integer + " ");
        }
        System.out.println();
    }

}
