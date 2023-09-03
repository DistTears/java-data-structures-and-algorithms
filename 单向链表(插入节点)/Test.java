import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 22:18
 */
/*
 * 该方法主要用于在链表中给定索引插入一个新的节点
 * ---------------------------------------------
 * 细节:就像加入第一个位置的节点一样,想要插入节点,就得先知道上一个节点的指针
 * */
public class Test implements Iterable<Integer> {
    private Node head;//头节点


    /*
     * 这是一个内部类,在其内部包含着,单向链表中一个节点的值和指向下一个节点的指针
     * 细节:在这里Node类为什么要用static修饰符修饰?
     * ---因为该类的内部没有使用到任何和外部类对象相关的属性和方法,所以可以进行修饰
     * */
    private static class Node {
        int vaule;//一个节点所包含的值
        Node next;//一个节点所指向下一个节点的指针

        public Node(int vaule, Node next) {
            this.vaule = vaule;
            this.next = next;
        }
    }

    /*
     * 作用:给链表添加第一个节点
     * 参数1:该参数是指要添加节点的值
     * */
    public void addFist(int vaule) {
        //1.当链表为空的时候,让头指针的指针直接指向该要添加的节点
        // head = new Node(vaule, null);
        //2.当链表不为空的时候,
        /*
         *步骤:新添加的节点的下一个指针的指向是下一个节点,头指针的指向是新的节点
         *  细节:因为现在的头指针指向的节点还是没添加新的节点前的第一个节点,所以头指针指向的节点就可以表示新节点的下一个节点指针
         * 的位置
         * */
        head = new Node(vaule, head);//因为当链表为空的时候,head指针初始为null,所以也可以直接用该式子表示
    }

    /*
     * 方法的作用:通过索引遍历链表返回索引对应的节点
     * 参数:想要搜寻节点的索引值
     * */
    private Node findNode(int index) {
        //通过遍历链表的节点,得到链表的索引
        int i = 0;
        for (Node p = head; p != null; p = p.next, i++) {
            if (i == index) {
                //如果索引符合范围,那么就返回该索引的节点
                return p;
            }
        }
        //如果索引不符合范围,那么就返回null
        return null;
    }

    /*
     * 方法的作用:通过给出的索引,找到该索引的节点最终找出该节点的值
     * */
    public int get(int index) {
        //1.先获取该索引的节点
        Node node = findNode(index);
        //2.判断
        if (node == null) {
            //如果索引越界,节点为null,则抛出异常
            throw new IllegalArgumentException(String.format("index[%d],索引不合法%n", index));
        } else {
            //如果正常则返回该节点的值
            return node.vaule;
        }
    }

    //=================================================================================================
    /*
     * 方法作用:向链表中根据给定索引,插入一个新的节点
     * 参数1:插入链表的索引
     * 参数2:插入链表的值
     * */
    public void insert(int index, int value) {
        //如果索引为0,则调用addFist方法直接插入头部
        if (index == 0) {
            addFist(value);
            //终止下面操作
            return;
        }
        //先根据索引,找到索引对应节点的上一个的节点
        Node node = findNode(index);
        //判断
        if (node == null) {
            //如果索引不合法,没有找到则抛出异常
            throw new IllegalArgumentException(String.format("index[%d],索引不合法%n", index));
        }
        //如果索引正确则开始插入
        /*
         * 将要插入索引的节点的上一个节点的指针指向新的节点,新的节点的指针指向索引下一个的节点
         * */
        node.next = new Node(value, node.next);
    }

    @Override
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {
            Node p = head;

            @Override
            public boolean hasNext() {
                return p != null;
            }

            @Override
            public Integer next() {
                int value = p.vaule;
                p = p.next;
                return value;
            }
        };
    }
}
