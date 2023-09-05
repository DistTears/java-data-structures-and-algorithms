/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-05
 * Time: 23:26
 */
public class Test {
    public static void main(String[] args) {
        //创建链表对象
        LinkList list = new LinkList();
        //添加链表
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);
        list.addFirst(5);
        //给链表添加尾节点
        list.addLast(6);
        list.addLast(7);
        list.addLast(8);
        //查找节点的值
        System.out.println(list.get(0));
        System.out.println(list.get(2));
        System.out.println(list.get(4));
        System.out.println(list.get(6));
        //删除头部的节点
        //list.removeFirst();
        //list.removeFirst();
        //删除任意的节点
        list.remove(2);
        list.remove(4);
        //遍历链表
        for (Integer integer : list) {
            System.out.print(integer + " ");
        }
    }
}
