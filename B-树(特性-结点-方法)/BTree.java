import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-19
 * Time: 16:07
 */
/*
 * B-树的两个关键词 - 度/阶
 * 度：degree - 指树中结点孩子数
 * 阶：order - 指所有结点孩子数最大值
 * ==================================================================================
 * B-树的一些特性：
 * 1.每个节点最多有m个孩子，其中m称为B-树的阶
 * 2.除根节点和叶子节点外，其他每个节点至少有ceil(m/2)个孩子
 * 3.若根节点不是叶子节点，则至少有两个孩子
 * 4.所有叶子节点都在同一层
 * 5.每个叶子节点都由n个关键字和n+1个指针组成
 * 6.关键字按非降序排列，即节点中的第i个关键字大于第i-1个关键字
 * ========================================================================================
 * */
public class BTree {
    /*
     * B-树Node节点的属性及其作用:
     * 1.key - 节点所含有的关键字，B-树节点中的关键字不止一个，使用数组保存
     * 2.childern - 节点所含有的子节点，B-树节点中的子节点也不止一个，使用数组保存
     * 3.keyNumber - 关键字数组中有效关键字的个数
     * 4.leaf - 是否是叶子节点的判断，叶子节点和普通节点的处理方式不一样
     * 5.t - 最小度数(最小孩子数)
     * ============================================================================================
     * B-树Node节点的方法及其作用：
     * 1.多路查找
     * 2.向指定索引处插入key
     * 3.向指定索引处插入child
     * */
    static class Node {
        int[] keys;//关键字
        Node[] children;//孩子节点
        int keyNumber;//有效关键字的个数
        boolean leaf;//是否是叶子节点
        int t;//最小度数

        public Node(int t) {//给定最小度数，初始化关键字数组和孩子数组
            this.t = t;
            this.children = new Node[2 * t];//一个节点最大的子节点个数，是度的2倍
            this.keys = new int[2 * t - 1];//一个节点最大的关键字个数，是度的2倍-1
        }
        //用于测试的toString类(用于观看关键字数组)

        @Override
        public String toString() {
            return Arrays.toString(Arrays.copyOfRange(keys, 0, keyNumber));
        }

        /*
         * 方法作用：多路查找
         * 参数：要查找的关键字
         * return：如果找到了要查找的关键字那么就返回此关键字的节点，如果没有找到，那么return null
         * 方法实现：首先，根据关键字数组，使用索引一个一个的去查找比对关键字
         * ---如果找到了，那么就直接return 此节点(this)
         * ---如果没找到，那么break退出循环
         * ---没找到的情况下，就需要判断此时被搜索的节点是否是叶子节点
         * ---如果是叶子节点，那么return null，说明没有找到此关键字的节点
         * ---如果不是叶子节点，那么就根据退出循环时，索引所处于的位置根据childern数组继续去递归查询，
         * ==========================================================================================
         * */
        Node get(int key) {
            int i = 0;//索引
            while (i < keyNumber) {//有效的关键字为循环条件
                if (keys[i] == key) {//找到了返回当前节点
                    return this;
                }
                if (keys[i] > key) {//如果发现此时关键字大于要查询的关键字，那么就退出循环
                    break;
                }
                i++;//索引更新
            }
            //走到这里说明当前节点没有找到要查询的关键字，进入孩子节点查询
            if (leaf) {
                return null;//如果当前节点是叶子节点，那么没有孩子节点，也没找到要查询的keyreturn null
            }
            return children[i].get(key);//如果存在孩子节点，那么就向i索引的孩子节点递归继续查找
        }

        /*
         * 方法作用：向关键字数组中指定索引的位置插入新的key
         * 参数1：要插入的key
         * 参数2：要插入的key的索引位置index
         * return：无
         * 方法实现：因为key关键字采用数组存储，索引，只需要将要插入的位置后面的元素向后面移动一个位置，
         * ---最后在index索引位置直接插入新的key即可，最后要注意更新keyNumber属性
         * ==========================================================================================
         * */
        void insertKey(int key, int index) {
            System.arraycopy(keys, index, keys, index + 1, keyNumber - index);//移动元素
            keys[index] = key;//插入元素
            keyNumber++;//更新keyNumber属性
        }

        /*
         * 方法作用：向孩子节点数组中指定索引的位置插入新的childern
         * 参数1：要插入的children
         * 参数2：要插入的children的索引位置index
         *  return：无
         *  方法实现：因为children数组采用数组存储，索引，只需要将要插入的位置后面的元素向后面移动一个位置，
         *  ---最后在index索引位置直接插入新的children即可
         * =============================================================================================
         * */
        void insertChild(Node children, int index) {
            System.arraycopy(this.children, index, this.children, index + 1, keyNumber - index);//移动元素
            this.children[index] = children;//插入元素
        }

    }

    /*
     * B-树中一些重要的属性及其作用：
     * 1.t - 因为一个树的度同样也是树中每一个节点的度，所以，该属性用于统一树的度
     * 2.MIN_KEY_NUMBER - 因为一个节点中至少要存储MIN_KEY_NUMBER个key，所以，该属性用于统一节点中存储key的最小值
     * 3.MAX_KEY_NUMBER - 因为一个节点中最多要存储MAX_KEY_NUMBER个key，所以，该属性用于统一节点中存储key
     * 4.root - B-树的根节点
     * ===============================================================================================
     *  * B-树中的一些基本方法：
     * 1.contains(int key) - 判断key是否存在
     * 2.put(int key) - 新增
     * 3.doPut() - 新增的递归方法
     * 4.split() - 处理当新增key后key为满后，将节点进行分裂的方法
     * 5.removeKey() - 删除指定index索引的key
     * 6.removeLeftmostKey() - 删除最左边的key
     * 7.removeRightmostKey() - 删除最右边的key
     * 8.removeChild() - 删除指定index索引的children
     * 9.removeLeftmostChild() - 删除最左边的children
     *  10.removeRightmostChild() - 删除最右边的children
     * 11.childLeftSibling() - 查找并返回孩子节点左边的兄弟节点
     * 12.childRightSibling() - 查找并返回孩子节点右边的兄弟节点
     * 13.moveToTarget(Node target) - 复制当前节点的key和child到target节点
     * 3.remove() - 删除
     * ================================================================================================
     * */
    int t;//无参下默认B-树最小的度是2
    final int MIN_KEY_NUMBER;//最小key数目
    final int MAX_KEY_NUMBER;//最大key数目
    Node root;//根节点

    public BTree() {//无参下，t默认是2
        this(2);
    }

    public BTree(int t) {//有参下，初始化key的最大值还有最小值
        this.t = t;
        this.MIN_KEY_NUMBER = t - 1;
        this.MAX_KEY_NUMBER = 2 * t - 1;
        root = new Node(t);
    }

    /*
     * 方法作用：判断key值是否存在
     * 参数：要判断的key值
     * return：如果存在则返回true，如果不存在则返回false
     * 方法实现：直接调用B-树中的多路查找get()方法即可，如果get()的返回值不为null，那么就说明找到了
     * ---否则，没找到
     * ============================================================================================
     * */
    boolean contains(int key) {
        return root.get(key) != null;
    }

    /*
     * 方法作用：插入key关键字
     * 参数：要插入的key值
     * return：无返回值
     * 方法实现：首先查找本节点中的插入位置i，如果没有空位(key被找到)，应该走更新的逻辑，目前什么也不做
     * ---停下来分两种情况：
     * ---1.如果节点是叶子节点，可以直接插入了
     * ---2.如果节点是非叶子节点，需要继续在children[i]中继续递归插入
     * ---无论哪种情况，插入完成后都可能超过keys数目限制，此时应执行节点分裂
     * ==============================================================================================
     * */
    void put(int key) {
        doPut(root, key, null, 0);
    }

    /*
     * 方法作用：因为增加节点的方法操作中存在递归，所以，这里作为增加key的递归方法
     * 参数1：要插入的节点
     * 参数2：要插入的key值
     * return：无
     * 方法实现：同上
     * ===============================================================================================
     * */
    void doPut(Node root, int key, Node parent, int index) {
        int i = 0;//索引
        while (i < root.keyNumber) {
            if (root.keys[i] == key) {//如果发现此节点，含有相同的key值，那么做更新逻辑
                return;
            }
            if (root.keys[i] > key) {//如果此时key大于要增加的key，那么就说明找到了要插入的位置，退出循环，进行判断
                break;
            }
            i++;
        }
        if (root.leaf) {//如果此节点是叶子节点，那么直接插入
            root.insertKey(key, i);
        } else {//否则走递归，向该节点索引为i的孩子节点继续判断
            doPut(root.children[i], key, root, i);
        }
        if (root.keyNumber == MAX_KEY_NUMBER) {
            //如果此时被插入节点的key已经满了，那么应该进行分裂节点处理
            split(root, parent, index);
        }
    }

    /*
     * 方法作用：当为节点添加key的时候，如果满了，那么需要进行更新分裂
     * 参数1:要分裂的节点
     * 参数2：要分裂的节点的父节点
     * 参数3：要分裂的节点位于父节点的索引
     * return：无
     * 方法实现：首先对要分裂的节点进行操作
     * ---1.创建right节点(分裂后大于left节点的)，把t以后的key和child都拷贝过去
     * ---2.t-1处的key插入parent的index处，index指left作为孩子时的索引
     * ---3.right节点作为parent的孩子插入到index+1处
     * =====================================================================================
     * */
    private void split(Node left, Node parent, int index) {
        /*
         * 如果分裂的是根节点，那么需要做出特别处理：
         * 1.创建一个新的根节点
         * 2.将此节点，作为创建新的根节点的索引为0的孩子节点
         * 3.将此B-树的根节点更新为该节点
         * 4.将parent节点更新为该节点
         * 5.将创建的根节点设置为非叶子节点
         * ==================================================================================
         * */
        if (parent == null) {
            Node newRoot = new Node(t);//创建新的根节点
            newRoot.insertChild(left, 0);//将此节点，作为创建新的根节点的索引为0的孩子节点
            this.root = newRoot;//将B-树的根节点更新为该节点
            parent = root;//更新parent节点
            newRoot.leaf = false;//设置为非叶子节点
        }
        Node right = new Node(t);//首先创建right节点
        right.leaf = left.leaf;//被分裂的节点是叶子节点还是非叶子节点，right节点和left节点保持一致
        System.arraycopy(left.keys, t, right.keys, 0, t - 1);//将left key中t索引后面的key拷贝进right
        if (!left.leaf) {//如果·被分裂的节点存在孩子节点，那么将被分裂节点个别孩子节点放入right节点的孩子节点
            System.arraycopy(left.children, t, right.children, 0, t);
        }
        parent.insertKey(left.keys[t - 1], index);//将t-1索引的key插入进parent节点的key中
        right.keyNumber = t - 1;//更新right节点的key数量
        left.keyNumber = t - 1;//更新left节点的key数量
        parent.insertChild(right, index + 1);//right节点作为parent的index+1的孩子节点插入
    }
}
