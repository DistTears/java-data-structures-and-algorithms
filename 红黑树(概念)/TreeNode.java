import javax.print.DocFlavor;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-19
 * Time: 11:12
 */
/*
 * 红黑树 - 概念：
 * ======================================================================
 * 什么是红黑树？ - 红黑树也是一种自平衡的二叉搜索树，比较AVL树(平衡二叉搜索树，插入和删除旋转的次数更少)
 * ------------------------------------------------------------------------------------------
 * 红黑树的特性：
 * 1.所有的结点都只有两种颜色：红色和黑色
 * 2.所有的null结点都是黑色
 * 3.红色的结点不能够相邻
 * 4.根节点都是黑色
 * 5.从根到任意一个叶子节点，黑色的结点的个数是相同的(自平衡)
 * --------------------------------------------------------------------------------------
 * */
/*
 * ===========================================================================
 * 类的作用：红黑树结点的类
 * 其中的属性：
 * 1.除了结点通用的键key，值val，左子节点left和右子结点right外还应该有
 * 2.父亲结点：parent
 * 3.结点的颜色：color
 * */
enum Color {
    RED, BALACK
}

public class TreeNode {
    int key;//键
    int val;//值
    TreeNode left;//左子节点
    TreeNode right;//右子节点
    TreeNode parent;//父亲结点
    Color color = Color.RED;//结点的颜色，默认是红色

    public TreeNode(int key, int val) {
        this.key = key;
        this.val = val;
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int key, int val, TreeNode left, TreeNode right, TreeNode parent, Color color) {
        this.key = key;
        this.val = val;
        this.left = left;
        this.right = right;
        this.parent = parent;
        this.color = color;
    }

    /*
     * =======================================================================
     * 方法作用：判断当前调用该方法的结点是否是左子节点
     * 参数：无
     * return：是左子节点则return true，否则，return false
     * 方法作用：
     * ---首先查看该结点的父节点是否存在，如果不存在父节点，那么就说明该节点不是左子节点
     * ---如果该父节点存在，那么再使用该结点的父节点的左子节点判断与当前节点是否一致，
     * ---如果一致则说明当前节点是左子节点
     * */
    public boolean isLeftTreeNode() {
        return parent != null && parent.left == this;
    }

    /*
     * ========================================================================
     * 方法作用：查看当前节点的叔叔节点(也就是父节点的兄弟节点)
     * 参数：无
     * return：返回当前节点的叔叔节点
     * 方法作用：
     * ---首先，如果当前节点的父节点或者爷爷节点都是null的情况下，是没有叔叔节点的(也就是当前节点为根节点，或者父亲节点是根节点的情况)
     * ---直接返回null
     * ---然后，判断如果当前节点的父节点是左子节点，那么就parent.parent调用其爷爷节点并.right，这就是叔叔节点
     * ---否则，就是右子节点，那么就parent.parent调用其爷爷节点并.left，这就是叔叔节点
     * */
    public TreeNode uncle() {
        if (parent == null || parent.parent == null) {
            //如果当前节点的父节点或者爷爷节点都是null的情况下，是没有叔叔节点的(也就是当前节点为根节点，或者父亲节点是根节点的情况)
            return null;
        }
        if (parent.isLeftTreeNode()) {
            //判断如果当前节点的父节点是左子节点，那么就parent.parent调用其爷爷节点并.right，这就是叔叔节点
            return parent.parent.right;
        } else {
            //就是右子节点，那么就parent.parent调用其爷爷节点并.left，这就是叔叔节点
            return parent.parent.left;
        }
    }

    /*
     * ===============================================================================
     * 方法作用：查找当前节点的兄弟类
     * 参数：无
     * return：返回当前节点的兄弟类
     * 方法实现：
     * 1.首先，如果当前节点的父亲类为null，那么说明当前节点是根节点，没有其兄弟节点return null
     * 2.然后，开始判断，如果当前节点是左子节点，那么return 当前节点父节点的右子节点
     * 3.如果当前节点是右子节点，那么return 当前节点父节点的左子节点
     * */
    public TreeNode sibling() {
        if (parent == null) {
            //如果当前节点的父亲类为null，那么说明当前节点是根节点，没有其兄弟节点return null
            return null;
        }
        if (this.isLeftTreeNode()) {
            //开始判断，如果当前节点是左子节点，那么return 当前节点父节点的右子节点
            return parent.right;
        } else {
            //如果当前节点是右子节点，那么return 当前节点父节点的左子节点
            return parent.left;
        }
    }
}

//红黑树的类
class RedBalackTree {
    TreeNode root;//树的根节点

    /*
     * =====================================================================
     * 方法作用：判断当前节点是否是红色
     * 参数：要判断的节点
     * return：是红色return true，否则，return false
     * 方法实现：当前节点不是null，并且其color属性==RED那么就是红色
     * */
    public Boolean isRed(TreeNode node) {
        return node != null && node.color == Color.RED;
    }

    /*
     * =====================================================================
     * 方法作用：判断当前节点是否是黑色
     * 参数：要判断的节点
     * return：是红色return false，否则，return true
     * 方法实现：当前节点不是null，并且其color属性==BALACK那么就是黑色
     * */
    public Boolean isBalack(TreeNode node) {
        return !isRed(node);
    }

    /*
     * ===================================================================
     * 方法作用：右旋红黑树
     * 参数：要被右旋的红黑树的根节点
     * return：无
     * 方法实现：
     * */
    public void rightRotat(TreeNode pink) {
        TreeNode parent = pink.parent;
        TreeNode yellow = pink.left;
        TreeNode green = yellow.right;
        if (green != null) {
            green.parent = pink;
        }
        yellow.right = pink;
        yellow.parent = parent;
        pink.left = green;
        pink.parent = yellow;
        if (parent == null) {
            root = yellow;
        } else if (parent.left == pink) {
            parent.left = yellow;
        } else {
            parent.right = yellow;
        }
    }

    /*
     * ===================================================================
     * 方法作用：左旋红黑树
     * 参数：要被左旋的红黑树的根节点
     * return：无
     * 方法实现：
     * */
    public void leftRotat(TreeNode pink) {
        TreeNode parent = pink.parent;
        TreeNode yellow = pink.right;
        TreeNode green = yellow.left;
        if (green != null) {
            green.parent = pink;
        }
        yellow.left = pink;
        yellow.parent = parent;
        pink.right = green;
        pink.parent = yellow;
        if (parent == null) {
            root = yellow;
        } else if (parent.right == pink) {
            parent.right = yellow;
        } else {
            parent.left = yellow;
        }
    }

    /*
     * =====================================================================
     * 方法作用：向红黑树中插入新的节点
     * 参数1：要插入的新节点的key键
     * 参数2：要插入的新节点的val值
     * return：无
     * 方法实现：
     * 1.首先，从根节点开始，去循环找到应该插入节点的位置
     * (1).如果，要插入的节点的key比当前节点小，那么就向左深入
     * (2).如果要插入的节点的key比当前节点大，那么就向右深入
     * (3).如果找到了，那么就创建该节点
     * (4).并在循环的时候记录当前节点的父节点
     * 2.将该新创建的节点，插入其应该插入的位置
     * (1).如果，要插入节点的key比父节点小，那么就插入到父节点的左子节点
     * (2).如果，要插入节点的key比父节点大，那么就插入到父节点的右子节点
     * (3)。如果，要插入的位置的父节点为null，那么说明该红黑树为null，将新创建的节点赋值给根节点即可
     3.插入完毕后，要更新节点的平衡，保持红黑树的规则
     */
    public void put(int key, int val) {
        TreeNode curr = root;
        TreeNode parent = null;
        //从根节点开始，去循环找到应该插入节点的位置
        while (curr != null) {
            parent = curr;
            if (key < curr.key) {
                //如果，要插入的节点的key比当前节点小，那么就向左深入
                curr = curr.left;
            } else if (key > curr.key) {
                //如果要插入的节点的key比当前节点大，那么就向右深入
                curr = curr.right;
            } else {
                //找到了就更新该节点
                curr.val = val;
                return;
            }
        }
        TreeNode inserted = new TreeNode(key, val);//创建要插入的节点
        if (parent == null) {
            //如果，要插入的位置的父节点为null，那么说明该红黑树为null，将新创建的节点赋值给根节点即可
            root = inserted;
        } else if (key < parent.left.key) {
            //如果，要插入节点的key比父节点小，那么就插入到父节点的左子节点
            parent.left = inserted;
            inserted.parent = parent;
        } else {
            //如果，要插入节点的key比父节点大，那么就插入到父节点的右子节点
            parent.right = inserted;
            inserted.parent = parent;
        }
        finxRedBalack(curr);//修复红黑树平衡
        return;
    }

    /*
     * =======================================================================================
     * 方法作用：修复插入或者删除节点后红黑树的平衡
     * 参数：新插入的节点
     * return：无
     * 方法实现：因为插入节点的父亲是红色，触发红红相邻
     * 1.插入节点是根节点，因为根节点必须是黑色的，所以变黑即可
     * 2.插入节点父亲是黑色的，无需调整
     * 3.当红红相邻，叔叔是红色的
     * (1).父亲变为黑色，为了保证黑色平衡，连带的叔叔也变为黑色
     * (2).祖父如果是黑色不变，会造成这颗子树黑色过多，因此祖先节点变成红色
     * (3).祖先如果变成红色，可能接着触发红红相邻，因此将对祖先进行递归调整
     * 4.当插入节点的父亲是红色，触发红红相邻，叔叔是黑色
     * (1).父亲为左孩子，插入节点也是左孩子，此时即LL不平衡
     * (2).父亲为左孩子，插入节点也是右孩子，此时即LR不平衡
     * (3).父亲为右孩子，插入节点也是右孩子，此时即RR不平衡
     * (4).父亲为右孩子，插入节点也是左孩子，此时即RL不平衡
     * */
    private void finxRedBalack(TreeNode inserted) {
        //1.插入节点是根节点，变黑即可
        if (inserted == root) {
            inserted.color = Color.BALACK;
            return;
        }
        //2.插入节点的父亲是黑色，无需调整
        if (isBalack(inserted.parent)) {
            return;
        }
        //3.当红红相邻，叔叔是红色的时候，需要父亲，叔叔变黑，祖先变红，然后对祖先进行递归处理
        TreeNode parent = inserted.parent;
        TreeNode uncle = inserted.uncle();
        TreeNode grandparent = parent.parent;
        if (isRed(uncle)) {
            parent.color = Color.BALACK;
            uncle.color = Color.BALACK;
            grandparent.color = Color.RED;
            finxRedBalack(grandparent);
            return;
        }
        //4.当红红相邻叔叔为黑色的时候
        if (parent.isLeftTreeNode() && inserted.isLeftTreeNode()) {
            //LL
            parent.color = Color.BALACK;
            grandparent.color = Color.RED;
            rightRotat(grandparent);
        } else if (parent.isLeftTreeNode()) {
            //LR
            leftRotat(parent);
            inserted.color = Color.BALACK;
            grandparent.color = Color.RED;
        } else if (!inserted.isLeftTreeNode()) {
            //RR
            parent.color = Color.BALACK;
            grandparent.color = Color.RED;
            leftRotat(grandparent);
        } else {
            //RL
            rightRotat(parent);
            inserted.color = Color.BALACK;
            grandparent.color = Color.RED;
            leftRotat(grandparent);
        }
    }

    /*
     * =========================================================================
     * 方法作用：查找删除节点
     * */
    TreeNode find(int key) {
        TreeNode p = root;
        while (p != null) {
            if (key < p.key) {
                p = p.left;
            } else if (p.key < key) {
                p = p.right;
            } else {
                return p;
            }
        }
        return null;
    }

    /*
     * ==========================================================================
     * 方法作用：查找剩余节点
     * */
    TreeNode findReplaced(TreeNode deleted) {
        if (deleted.left == null && deleted.right == null) {
            return null;
        }
        if (deleted.left == null) {
            return deleted.right;
        }
        if (deleted.right == null) {
            return deleted.left;
        }
        TreeNode s = deleted.right;
        while (s.left != null) {
            s = s.left;
        }
        return s;
    }

    /*
     * =========================================================================
     * 方法作用：删除指定key键的节点
     * 方法实现：会用到李代桃僵的技巧，遇到黑黑不平衡进行调整
     * */
    public void remove(int key) {
        TreeNode deleted = find(key);
        if (deleted == null) {
            return;
        }
        doRemove(deleted);
    }

    /*
     * ==================================================================================
     * 方法作用：递归实现删除指定key键的节点
     * */
    private void doRemove(TreeNode deleted) {
        TreeNode replace = findReplaced(deleted);
        TreeNode parent = deleted.parent;
        //没有孩子
        if (replace == null) {
            //case 1
            if (deleted == root) {
                root = null;
            } else {
                if (isBalack(deleted)) {
                    //复杂处理
                    finxRedBalack(replace);
                } else {
                    //红色叶子，无需任何处理
                }
                if (deleted.isLeftTreeNode()) {
                    parent.left = null;
                } else {
                    parent.right = null;
                }
                deleted.right = null;
            }
            return;
        }
        //只有一个孩子
        if (deleted.left == null || deleted.right == null) {
            //case 1 删除的是根节点
            if (deleted == root) {
                root.key = replace.key;
                root.val = replace.val;
                root.left = root.right = null;
            } else {
                if (deleted.isLeftTreeNode()) {
                    parent.left = replace;
                } else {
                    parent.right = replace;
                }
                replace.parent = parent;
                deleted.left = deleted.right = deleted.parent = null;
                if (isBalack(deleted) && isBalack(replace)) {
                    //复杂处理
                    finxRedBalack(replace);
                } else {
                    //case 2
                    replace.color = Color.BALACK;
                }
            }
            return;
        }
        //case 0 有两个孩子=>有一个孩子或者没有孩子
        int t = deleted.key;
        deleted.key = replace.key;
        replace.key = t;
        Object v = deleted.val;
        deleted.val = replace.val;
        replace.val = (int) v;
        doRemove(replace);
    }

    /*
     * =================================================================================
     * 方法作用：处理双黑
     * */
    private void fixDoubleBlack(TreeNode x) {
        if (x == root) {
            return;
        }
        TreeNode parent = x.parent;
        TreeNode sibling = x.sibling();
        //case 3
        if (isRed(sibling)) {
            if (x.isLeftTreeNode()) {
                leftRotat(parent);
            } else {
                rightRotat(parent);
            }

            parent.color = Color.RED;
            sibling.color = Color.BALACK;
            finxRedBalack(x);
            return;
        }
        if (sibling != null) {
            //case 4
            if (isBalack(sibling.left) && isBalack(sibling.right)) {
                sibling.color = Color.RED;

                if (isRed(parent)) {
                    parent.color = Color.BALACK;
                } else {
                    finxRedBalack(parent);
                }
            } else {
                //case 5
                //LL
                if (sibling.isLeftTreeNode() && isRed(sibling.left)) {
                    rightRotat(parent);
                    sibling.left.color = Color.BALACK;
                    sibling.color = parent.color;
                }
                //LR
                else if (sibling.isLeftTreeNode() && isRed(sibling.right)) {
                    sibling.right.color = parent.color;
                    leftRotat(sibling);
                    rightRotat(parent);

                }
                parent.color = Color.BALACK;
            }
        } else {
            finxRedBalack(parent);
        }
    }
}
