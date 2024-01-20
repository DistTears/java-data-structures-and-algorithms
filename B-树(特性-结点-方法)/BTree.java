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
     * 5.removeKey() - 删除指定index索引的key
       6.removeLeftmostKey() - 删除最左边的key
       7.removeRightmostKey() - 删除最右边的key
       8.removeChild() - 删除指定index索引的children
       9.removeLeftmostChild() - 删除最左边的children
       10.removeRightmostChild() - 删除最右边的children
       11.childLeftSibling() - 查找并返回孩子节点左边的兄弟节点
       12.childRightSibling() - 查找并返回孩子节点右边的兄弟节点
       13.moveToTarget(Node target) - 复制当前节点的key和child到target节点
       * =========================================================================================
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

        /*
         * 方法作用：删除指定索引index索引的key
         * 参数：指定的索引index
         * return：返回那个被删除的key值
         * 方法实现：首先将index索引的key值保存下来，用于返回
         * ---然后调用System.arraycopy()方法，将index索引后面的key值向前移动一个位置
         * ============================================================================================
         * */
        public int removeKey(int index) {
            int key = keys[index];//保留被删除的索引index的key
            //将index后面的key元素，向前移动一个位置
            System.arraycopy(keys, index + 1, keys, index, --keyNumber - index);
            return key;//最后返回那个被删除的key
        }

        /*
         * 方法作用：删除最左边的key值
         * 参数：无
         * return：返回被删除的那个key值
         * 方法实现：调用removeKey()方法，传入参数为0索引，并将其返回值返回即可
         * ==============================================================================================
         * */
        public int removeLeftmostKey() {
            return removeKey(0);
        }

        /*
         * 方法作用：删除最右边的key值
         * 参数：无
         * return：返回被删除的那个key值
         * 方法实现：调用removeKey()方法，传入参数为root节点的key数量-1，并将其返回值返回即可
         * ==============================================================================================
         * */
        public int removeRightmostKey() {
            return removeKey(keyNumber - 1);
        }

        /*
         * 方法作用：删除指定索引位置的孩子节点
         * 参数：指定的索引
         * return：返回那个被删除的孩子节点
         * 方法实现：首先，保存下来index索引位置的孩子节点
         * ---然后，将index索引后面的孩子节点都向前移动一个位置，
         * ---最后，返回那个被删除的孩子节点
         * ===============================================================================================
         * */
        public Node removeChild(int index) {//1 2 3 4 5 key = 4
            Node child = children[index];//保存被删除的孩子节点
            System.arraycopy(children, index + 1, children, index, keyNumber - index);
            return child;
        }

        /*
         * 方法作用：删除最左边的那个孩子节点
         * 参数：无
         * return：返回被删除的那个孩子节点
         * 方法实现：调用removeChild()方法，传入参数为0，并将其返回值返回即可
         *  ================================================================================================
         * */
        public Node removeLeftmostChild() {
            return removeChild(0);
        }

        /*
         * 方法作用：删除最右边的那个孩子节点
         * 参数：无
         * return：返回被删除的那个孩子节点
         * 方法实现：调用removeChild()方法，传入参数为keyNumber，并将其返回值返回即可
         *  ===============================================================================================
         * */
        public Node removeRightmostChild() {
            return removeChild(keyNumber);
        }

        /*
         * 方法作用：查找并删除指定索引孩子节点的左兄弟节点
         * 参数：指定的索引index
         * return：返回指定索引孩子节点的左兄弟节点
         * 方法实现：判断该节点是否已经是最左边的节点，如果是则没有左兄弟节点，返回null，
         * ---否则，该节点还存在左节点，返回，index-1的节点
         *  ================================================================================================================
         * */
        public Node childLeftSibling(int index) {
            return index > 0 ? children[index - 1] : null;
        }

        /*
         * 方法作用：查找并删除指定索引孩子节点的右兄弟节点
         * 参数：指定的索引index
         *  return：返回指定索引孩子节点的右兄弟节点
         *  方法实现：判断该节点是否已经是最右边的节点，如果是则没有右兄弟节点，返回null，
         *  ---否则，该节点还存在右节点，返回，index+1的节点
         *   ================================================================================================================
         * */
        public Node childRightSibling(int index) {
            return index == keyNumber ? null : children[index + 1];
        }

        /*
         * 方法作用：复制当前节点的所用key和child拼接到target
         * 参数：被复制向的target
         * return：无
         * 方法实现：因为是将当前节点的key和child拼接到target中，索引先保留target.keyNumber的长度
         * ---然后，判断是否是叶子节点，如果非叶子节点，那么就存在孩子节点，将孩子节点拼接到target后面
         * ---最后，将key拼接到target后面即可。
         *  =================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================================
         * */
        void moveToTarget(Node target) {
            int start = target.keyNumber + 1;//由于孩子节点是key+1,索引为了不覆盖住最后的孩子节点，这里需要+1
            if (!leaf) {
                for (int i = 0; i <= keyNumber; i++) {
                    target.children[start + i] = children[i];
                }
            }
            for (int i = 0; i < keyNumber; i++) {
                target.keys[target.keyNumber++] = keys[i];
            }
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
     * 5.remove() - 删除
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

    /*
     * 方法作用：remove()方法，删除指定的key值
     * 参数：指定的key值
     *  返回值：无
     * 方法实现：通过递归方法进行实现
     *  ==================================================================================
     * */
    public void remove(int key) {
        doRemove(null, root, 0, key);
    }

    /*
     * 方法实现：实现删除key值的递归方法
     * 参数1：要被查询key的节点，起始是根节点
     * 参数2：要被删除的key值
     * return：无
     * 方法实现：实现，去当前节点中查找指定的key值是否存在，循环退出的条件是-走到key值最后
     * ---当发现当前索引的key值大于或者等于指定的key值的时候，退出循环，保留此时退出循环时的索引i
     * ---退出循环后，开始执行以下6步：
     * ---1.如果当前节点是叶子节点，没找到的情况
     * ---2.如果当前节点是叶子节点，找到了的情况
     * ---3.如果当前节点是非叶子节点，没找到的情况
     * ---4.如果当前节点是非叶子节点，找到了的情况
     * ---5.当删除key后<下限，需要对当前节点进行平衡
     * ---6.对根节点做特殊处理
     *
     * */
    private void doRemove(Node parent, Node node, int index, int key) {
        int i = 0;//索引
        while (i < node.keyNumber) {
            if (node.keys[i] >= key) {//如果大于或者等于指定的key，那么就退出循环，保留此时的i
                break;
            }
            i++;
        }
        if (node.leaf) {//如果当前节点是叶子节点
            if (!found(node, key, i)) {
                //case1：没找到 - 直接返回，不做任何处理-不平衡处理
                return;
            } else {
                //case2：找到了指定的key - 删除此节点中的key值，并平衡处理
                node.removeKey(i);
            }
        } else {//当前节点是非叶子节点
            if (!found(node, key, i)) {
                //case3：没找到 - 递归进入其孩子节点继续寻找
                doRemove(node, node.children[i], i, key);
            } else {
                //case4：找到了指定的key
                //1.首先找到其后继孩子节点
                Node s = node.children[i + 1];
                //2.然后找到其直接后继节点
                while (!s.leaf) {
                    s = s.children[0];
                }
                //3.提取其最左边的key值
                int skey = s.keys[0];
                //4.将最左边的key值替换要被删除的key
                node.keys[i] = skey;
                //5.递归将此sky值进行删除
                doRemove(node, node.children[i + 1], i + 1, skey);
            }
        }
        //最后对删除key后<下限的节点进行平衡处理
        if (node.keyNumber < MIN_KEY_NUMBER) {
            //平衡处理
            balance(parent, node, i);
        }
    }

    /*
     * 方法作用：对删除后不满足条件的节点进行平衡处理
     * 参数1：做平衡处理节点的父节点
     * 参数2：做平衡处理的节点
     * 参数3：做平衡处理的节点在父节点中的索引
     * return：无
     * 方法实现：
     * ---1.当前节点小于下限，左兄弟节点富裕，那么进行右旋
     * ---2.当前节点小于下限，右兄弟节点富裕，那么进行左旋
     * ---3.当前节点小于下限，左右兄弟节点都不富裕，那么向左合并
     * ===============================================================================================
     * */
    private void balance(Node parent, Node node, int i) {
        if (node == root) {
            //case6：如果当前节点是根节点，那么目前不做处理
            //处理：1.如果根节点的key不存在，而且只有一个孩子节点，那么就将此孩子节点作为根节点
            //---2.如果根节点不存在孩子节点，那么上述要求就无法实现
            if (node.keyNumber == 0 && node.children[0] != null) {
                root = node.children[0];
            }
            return;
        }
        Node left = node.childLeftSibling(i);//当前节点的左兄弟节点
        Node right = node.childRightSibling(i);//当前节点的右兄弟节点
        if (left != null && left.keyNumber > MIN_KEY_NUMBER) {
            //case5-1：如果左兄弟节点存在，且富裕，那么进行右旋
            //1.先把父节点中位于i-1索引的key值插入到当前节点的0索引位置
            node.insertKey(parent.removeKey(i - 1), 0);
            //2.如果左子兄弟节点，是非叶子节点，那么将其最右边的孩子节点，插入到当前节点孩子节点的0索引处
            if (!left.leaf) {
                node.insertChild(left.removeRightmostChild(), 0);
            }
            //3.左子节点的最右边的key值覆盖parent节点中索引为i-1位置的key
            parent.keys[i - 1] = left.removeRightmostKey();
            return;
        }
        if (right != null && right.keyNumber > MIN_KEY_NUMBER) {
            //case5-2：如果右兄弟节点存在，且富裕，那么进行左旋
            //1.先把父节点中位于i索引的key值插入到当前节点的最右边位置
            node.insertKey(parent.removeKey(i), right.keyNumber);
            //2.如果右子兄弟节点，是非叶子节点，那么将其最左边的孩子节点，插入到当前节点孩子节点的最右边索引处
            if (!right.leaf) {
                node.insertChild(right.removeLeftmostChild(), node.keyNumber + 1);
            }
            //3.右子节点的最左边的key值覆盖parent节点中索引为i位置的key
            parent.keys[i] = right.removeLeftmostKey();
            return;
        }
        //case5-3：如果左右兄弟节点都不存在或者都不富裕，那么进行合并
        if (left != null) {
            //如果左兄弟存在，那么将自己向左兄弟合并
            //1.将当前要平衡的节点从父节点中删除
            parent.removeChild(i);
            //2.将父节点中的位于i-1位置的key插入到左兄弟节点的最右边
            left.insertKey(parent.removeKey(i - 1), left.keyNumber);
            //3.将要平衡的节点的key以及孩子都插入到左兄弟节点的尾部
            node.moveToTarget(left);
        } else {
            //如果左兄弟不存在，那么将右兄弟节点向自己合并
            //1.将右兄弟节点从父节点中删除
            parent.removeChild(i + 1);
            //2.将父节点中位于i位置的key插入到自己节点的最右边
            node.insertKey(parent.removeKey(i), node.keyNumber);
            //3.将右兄弟的节点的key以及孩子都插入到自己节点的尾部
            assert right != null;
            right.moveToTarget(node);
        }
    }

    //找到了的情况
    private static boolean found(Node node, int key, int i) {
        return i < node.keyNumber && node.keys[i] == key;
    }

}

