/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-09-03
 * Time: 17:14
 */
/*
 * 在java底层一个单项链表的写法
 * =============================================================
 * 此处只有一个方法:给链表添加排行第一的节点
 * */
public class Test {
    private Note head;//头节点

    /*
     * 这是一个内部类,在其内部包含着,单向链表中一个节点的值和指向下一个节点的指针
     * */
    private class Note {
        private int vaule;//一个节点所包含的值
        private Note next;//一个节点所指向下一个节点的指针

        public Note(int vaule, Note next) {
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
        head = new Note(vaule, null);
        //2.当链表不为空的时候,
        /*
         *步骤:新添加的节点的下一个指针的指向是下一个节点,头指针的指向是新的节点
         *  细节:因为现在的头指针指向的节点还是没添加新的节点前的第一个节点,所以头指针指向的节点就可以表示新节点的下一个节点指针
         * 的位置
         * */
        head = new Note(vaule, head);//因为当链表为空的时候,head指针初始为null,所以也可以直接用该式子表示
    }
}
