import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-12
 * Time: 15:25
 */
/*
 * 二叉搜索树的增删查改
 * ==========================================================
 * 二叉搜索树的一些方法：
 * 1.查 - get(int key)方法 - 可以根据给定的键进行查值
 * 2.最小值 - min()方法 - 在树中找到那个键最小的那个结点的值
 * 3.最大值 - max()方法 - 在树中找到那个键最大的那个结点的值
 * 4.插入 - put(int key,Object value) - 向树中插入一个节点(如果存在则更新，如果不存在则插入)
 * 5.查找前任 - predecessor(int key) - 找出指定键key的前任的值
 * 6.查找后任 - successor(int key) - 查找指定键key的后任的值
 * 7.删除 - deleted(int key) - 删除指定键key的节点
 * ==========================================================
 *
 * */

public class SearchTree {
    TreeNode root = null;//表示二叉搜索树的根节点

    public SearchTree(TreeNode root) {
        this.root = root;
    }

    /*
     * 类的作用：二叉搜索树的结点类
     * 类的属性：
     * 1.key - 代表每一个结点的键
     * 2.value - 代表每一个结点的值
     * 3.left - 代表结点的左子结点
     * 4.right - 代表结点的右子节点
     * */
    static class TreeNode {
        int key;//键
        Object value;//值
        TreeNode left;//结点的左子节点
        TreeNode right;//结点的右子节点

        public TreeNode(int key) {
            this.key = key;
        }

        public TreeNode(int key, Object value) {
            this.key = key;
            this.value = value;
        }

        public TreeNode(int key, Object value, TreeNode left, TreeNode right) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    /*
    ==========================================================================
     * 方法作用：从二叉搜索树中去查找给定键的值
     * 参数：键
     * return：返回查找到的结点的值
     * 方法实现：首先，由于二叉树的特性可知，任何一个结点的左子树的结点都比该结点小，右子树都比该结点的大
     * ---那么，我们就可以使用递归很容易的将其实现出来
     * ---1.如果给定的键是小于根结点的键的，那么就深入递归根节点的左子节点
     * ---2.如果给定的键是大于根结点的键的，那么就深入递归根结点的右子节点
     * ---3.否则，那么给定的键就是等于根节点的键，那么就返回该结点的值
     * ---最后，如果深入到的键为null，那么就说明没有结点了，递归终止
     * */
    public Object get(int key) {
        return doGet1(root, key);
    }

    /*
    ==========================================================================
    * 方法作用：根据键去查找值的递归算法
    * */
    private Object doGet1(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.key > key) {
            return doGet1(root.left, key);
        } else if (root.key < key) {
            return doGet1(root.right, key);
        } else {
            return root.value;
        }
    }

    /*
     * =========================================================================
     * 方法作用：根据键去查找值的非递归算法
     * 要注意的是：如果递归的返回条件就是深入递归的话，那么非递归的方法会比递归的方法更快
     * */
    private Object doGet2(int key) {
        TreeNode curr = root;//树的根节点
        while (curr != null) {
            if (key < curr.key) {
                curr = curr.left;
            } else if (key > curr.key) {
                curr = curr.right;
            } else {
                return curr.value;
            }
        }
        return null;//如果没有就是不存在该结点
    }

    /*
     * ============================================================================
     * 方法作用：在树中找到键最小的那个结点的值
     * 参数：无
     * return：键最小的那个结点的值
     * 方法实现：由于二叉搜索树的特性可知，如果想要找到树中键最大的那个结点的值，那么只需要找到树中最左边的那个结点的值
     * ---返回即可，因为，在二叉搜索树中，任意节点的左子树的键都比该节点小，右子树的键都比该节点大。
     * */
    public Object min() {
        return doMin1(root);
    }

    /*
     * ==============================================================================
     * 方法作用：递归实现，在树中找到键最小的那个节点的值
     * */
    private Object doMin1(TreeNode root) {
        if (root == null) {//如果根节点为null，那么说明没有子节点，那么更不能存在最小的那个值，返回null即可
            return null;
        }
        if (root.left == null) {//如果该节点不存在左子节点，那么该节点就是该树中最左边的那个节点
            return root.value;
        }
        return doMin1(root.left);//继续向左子节点递归
    }

    /*
     * ===================================================================================
     * 方法作用：非递归实现，在树中肇东键最小的那个节点的值
     * */
    private Object doMin2() {
        if (root == null) {
            return null;
        }
        TreeNode curr = root;//树的根节点
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.value;
    }

    /*
     * ============================================================================
     * 方法作用：在树中找到键最大的那个结点的值
     * 参数：无
     * return：键最小的那个结点的值
     * 方法实现：由于二叉搜索树的特性可知，如果想要找到树中键最大的那个结点的值，那么只需要找到树中最左边的那个结点的值
     * ---返回即可，因为，在二叉搜索树中，任意节点的左子树的键都比该节点小，右子树的键都比该节点大。
     * */
    public Object max() {
        return doMax1(root);
    }

    /*
     * ==============================================================================
     * 方法作用：递归实现，在树中找到键最小的那个节点的值
     * */
    private Object doMax1(TreeNode root) {
        if (root == null) {//如果根节点为null，那么说明没有子节点，那么更不能存在最大的那个值，返回null即可
            return null;
        }
        if (root.right == null) {//如果该节点不存在左子节点，那么该节点就是该树中最右边的那个节点
            return root.value;
        }
        return doMax1(root.right);//继续向右子节点递归
    }

    /*
     * ===================================================================================
     * 方法作用：非递归实现，在树中找到键最大的那个节点的值
     * */
    private Object doMax2() {
        if (root == null) {
            return null;
        }
        TreeNode curr = root;//树的根节点
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.value;
    }

    /*
     * =====================================================================================
     * 方法作用：向二叉树中插入新的节点(如果存在，那么将找到并更新，如果不存在，那么就插入)
     * 参数1：要插入节点的键
     * 参数2：要插入节点的值
     * return：void
     * 方法实现：由于该插入方法存在特殊要求(如果存在，那么将其找到并更新，如果不存在，那么就将其插入)，
     * ---所以，我们在实现之前：
     * 1.首先，我们需要在该二叉树中寻找该节点
     * 2.如果找到了该节点，那么就更新该节点的值即可
     * 3.如果没找到该节点，那么就将该节点插入应该插入的位置即可(先找到其父节点，在判断是左子节点还是右子节点)
     * 4.要注意的是：如果该树为空，将该新的节点作为树的根节点即可
     * */
    public void put(int key, Object value) {
        TreeNode curr = root;//树的根节点
        TreeNode parent = null;//树的根节点
        if (curr == null) {//如果树的根节点为空，那么将该新的节点作为树的根节点
            root = new TreeNode(key, value);
        }
        while (curr != null) {//循环去找到该树中是否存在该节点
            parent = curr;//记录上一次的节点
            if (key < curr.key) {
                curr = curr.left;
            } else if (key > curr.key) {
                curr = curr.right;
            } else {
                //如果存在该节点，就更新该节点的值
                curr.value = value;
                return;
            }
        }
        //如果不存在该节点，就创建该节点并将其插入到二叉搜索树中
        if (key < parent.key) {
            //该节点的键小于父节点的键，作为父节点的左子树
            parent.left = new TreeNode(key, value);
        } else {
            //该节点的键大于父节点的键，作为父节点的右子树
            parent.right = new TreeNode(key, value);
        }
    }

    /*
    ========================================================================
     * 方法作用：找到指定键的前任节点的值
     * 参数：指定的键
     * return：返回指定键的前任节点的值
     * 方法实现：
     首先，先去二叉树中去寻找该节点，找到该节点后，保存该节点的位置，然后执行两大操作
     1.若该节点存在左子树，该节点的前任就是左子树中最大的那个键的节点，return该最大节点的值即可
     2.若该节点不存在左子树，那么该节点的前任就是从左而来的该节点的一个距离最近的祖先，
     ---然后，返回该祖先的值即可
     * */
    public Object predecessor(int key) {
        TreeNode curr = root;//根节点
        TreeNode ancestor = null;//一个节点的距离最近的从左向右走的祖先节点
        while (curr != null) {//循环寻找键为key的节点
            if (key < curr.key) {//如果要寻找的key比根节点的key小
                curr = curr.left;//那么就向根节点的左子树找
            } else if (key > curr.key) {//如果要寻找的key比根节点的key大
                ancestor = curr;//将向右的节点记录下来
                curr = curr.right;//那么就向根节点的右子树找
            } else {
                break;//此时的curr就是键为key的节点
            }
        }
        if (curr == null) {//如果curr的值为null，那么就说明没有找到该节点
            return null;
        }
        if (curr.left != null) {//如果curr节点存在左子树，则前任就是左子树中最大键的那个节点
            return doMax1(curr.left);
        } else {//如果curr不存在左子树，则前任就是从左向右距离最近的该节点的祖先节点
            return ancestor == null ? null : ancestor.value;
        }
    }

    /*
    ========================================================================
     * 方法作用：找到指定键的后任节点的值
     * 参数：指定的键
     * return：返回指定键的后任节点的值
     * 方法实现：
     首先，先去二叉树中去寻找该节点，找到该节点后，保存该节点的位置，然后执行两大操作
     1.若该节点存在右子树，该节点的前任就是右子树中最小的那个键的节点，return该最小节点的值即可
     2.若该节点不存在左子树，那么该节点的后任就是从右而来的该节点的一个距离最近的祖先，
     ---然后，返回该祖先的值即可
     * */
    public Object successor(int key) {
        TreeNode curr = root;//根节点
        TreeNode ancestor = null;//一个节点的距离最近的从左向右走的祖先节点
        while (curr != null) {//循环寻找键为key的节点
            if (key < curr.key) {//如果要寻找的key比根节点的key小
                ancestor = curr;//将向右的节点记录下来
                curr = curr.left;//那么就向根节点的左子树找
            } else if (key > curr.key) {//如果要寻找的key比根节点的key大
                curr = curr.right;//那么就向根节点的右子树找
            } else {
                break;//此时的curr就是键为key的节点
            }
        }
        if (curr == null) {//如果curr的值为null，那么就说明没有找到该节点
            return null;
        }
        if (curr.right != null) {//如果curr节点存在右子树，则前任就是右子树中最大键的那个节点
            return doMin1(curr.right);
        } else {//如果curr不存在右子树，则前任就是从右向左距离最近的该节点的祖先节点
            return ancestor == null ? null : ancestor.value;
        }
    }

    /*
    ======================================================================================
     * 方法作用：删除指定key键的节点
     * 参数：指定的key键
     * return：返回被删除的那个节点的值
     * 方法实现：二叉搜索树的删除，有四种特殊的情况：
     * 1.当被删除的节点的左子节点存在，但是不存在右子节点的时候：
     ---这个时候，只需要把左子节点托孤到被删除节点的父节点上就可以
       2.当被删除的节点的左子节点不存在，存在右子节点的时候：
     ---这个时候，只需要把右子节点托孤到被删除节点的父节点上就可以
       3.当被删除节点的左子节点和右子节点都不存在的时候：
     ---这个时候，只需要把null托孤给被删除节点的父节点上就可以(不过因为前两个节点的特性，解决前两个
     ---的时候，就可以解决这个问题)
       4.当被删除节点的左子节点和右子节点都存在的时候：
     ---首先，先要去找到该被删除节点的后任节点的位置：
     1.如果，后任节点和被删除节点处于一个相邻的位置，那么直接将后任节点顶上即可
     2.如果，后任节点和被删除节点不处于一个相邻的位置，那么要首先处理后任节点的子节点
     ---然后，再将该后任节点顶上被删除的节点
     * */
    public Object deleted(int key) {
        TreeNode curr = root;//根节点
        TreeNode parent = curr;//被删除节点的父节点
        while (curr != null) {
            if (key < curr.key) {
                parent = curr;
                curr = curr.left;
            } else if (key > curr.key) {
                parent = curr;
                curr = curr.right;
            } else {
                break;
            }
        }
        if (curr == null) {
            return null;//如果curr节点为null，那么说明没找到
        }
        if (curr.left == null) {//情况1 情况3
            shift(parent, curr, curr.right);
        } else if (curr.right == null) {//情况2
            shift(parent, curr, curr.left);
        } else {
            //情况4
            //先去找到被删除的节点的后任节点
            TreeNode s = curr.right;//被删除节点的后任节点
            TreeNode sparent = curr;//后任节点的父节点
            while (s.left != null) {
                sparent = s;
                s = s.left;//被删除节点的右子树的最小的那个节点就是被删除节点的后任节点
            }
            if (sparent != curr) {//如果被删除的节点和后任节点不相邻
                shift(sparent, s, s.right);//先处理后任节点的右子节点
                //(为什么只处理右子节而不去处理左子节点?
                //---因为s是被删除节点curr的后任节点，也就是curr左子树中最小的那个节点
                // ---既然是最小的那个节点，那么根据二叉搜索树的特性，那么该节点就不可能存在左子节点)
                s.right = curr.right;//然后，更新后任节点右指向
            }
            //下面是相邻或者不相邻都要做的处理
            shift(parent, curr, s);//如果相邻，那么就顶上被删除元素的后任即可
            s.left = curr.right;//最后更新后任节点的左指向
        }
        return curr.value;
    }

    /*
     * ================================================================
     * 方法作用：托孤方法
     * 参数1：父节点
     * 参数2：被删除的节点
     * 参数3：子节点
     * */
    private void shift(TreeNode parent, TreeNode deleted, TreeNode child) {
        if (parent == null) {
            root = child;//如果父节点不存在，那么直接将子节点顶上根节点
        } else if (deleted == parent.left) {
            parent.left = child;//如果被删除的节点是父节点的左子节点，那么将子节点顶入父节点的左子节点
        } else {
            parent.right = child;////如果被删除的节点是父节点的右子节点，那么将子节点顶入父节点的右子节点
        }
    }

    /*
     * 方法作用：递归实现二叉搜索树的删除
     * 参数1：二叉搜索树的起始节点
     * 参数2：要被删除的节点的键key
     * 参数3：添加被删除的节点的值
     * return：返回值是被删除的节点的一个子节点
     * 方法实现：
     * 1.首先，如果起始节点是null，那么其更不可能存在子节点，那么直接返回null即可
     * 2.然后，如果要寻找的key键比当前起始节点的key键小，那么就向起始节点的左子节点继续深入递归
     * ---并且，因为当该节点深入后如果找到了要被删除的节点的时候，要进行返回在这个地方，此时要把
     * ---该被删除的节点的子节点作为起始节点的左子节点，并返回该起始节点
     * 3.如果要寻找的key键比当前起始节点的key键大，那么就向起始节点的左子节点继续深入递归
     * ---并且，因为当该节点深入后如果找到了要被删除的节点的时候，要进行返回在这个地方，此时要把
     * ---该被删除的节点的子节点作为起始节点的右子节点，并返回该起始节点
     * ============上面的都是找不到的情况下，进行递归的处理===================
     * 4.如果，发现找到了那个要被删除的节点key
     * (1).情况1：如果该节点只存在左子节点，那么就直接返回该节点的左子节点即可
     * (2).情况2：如果该节点只存在右子节点，那么就直接返回该节点的右子节点即可
     * (3).情况4：如果该节点左右子节点都存在，那么就去找到该节点的后任节点
     * ---如果，该节点和后任节点相邻，那么直接返回该后任节点即可，并记得修改后任节点的左子节点的指向
     * ---如果，该节点和后任节点不相邻，那么应该先对该后任节点进行删除，然后再进行返回
     *
     * */
    public TreeNode doDelete(TreeNode node, int key, ArrayList<Object> result) {
        if (node == null) {
            return null;//如果起始节点就是null，那么也不可能有子节点，返回null
        }
        if (key < node.key) {
            //如果要查找的节点的key小于起始节点的key，那么就递归向左子节点
            node.left = doDelete(node.left, key, result);//并将删除节点的子节点重新连接起始节点的左子节点
            return node;
        }
        if (key > node.key) {
            //如果要查找的节点的key大于起始节点的key，那么就递归向右子节点
            node.right = doDelete(node.right, key, result);//并将删除节点的子节点重新连接起始节点的右子节点
            return node;
        }
        //如果找到了那个要被删除的节点
        result.add(node.value);//把被删除的节点添加进去
        if (node.left == null) {
            //如果该节点只存在右子节点，那么就将右子节点返回连接到该被删除节点的父节点的应该的位置
            return node.right;
        }
        if (node.right == null) {
            //如果该节点只存在左子节点，那么就将左子节点返回连接到该被删除节点的父节点的应该的位置
            return node.left;
        }
        //如果两个节点都存在
        TreeNode s = node.right;
        while (s.left != null) {
            s = s.left;//找到该被删除节点的后任节点
        }
        s.right = doDelete(node.right, s.key, new ArrayList<>());//如果后任和被删除节点不相邻，那么就先将该后任节点
        //从原位置删除，再更新后任节点的右指向
        //如果相邻的话，那么该后任节点一定是被删除节点的右子树，只需更改左子节点的指向即可
        s.left = node.left;//更新该后任节点的左指向
        return s;//返回该后任节点即可
    }

    /*
     * ===================================================================================
     * 方法作用：找到比指定key小的那些节点的值
     * 参数：指定的一个键key
     * return：返回储存符合条件的节点的集合
     * 方法实现：使用中序遍历该二叉搜索树，并在处理值的时候，添加判断，如果符合条件，那么就将该节点存入集合当中
     * ---当然，根据二叉搜索树的特性还有优化算法效率，当发现节点的key大于给定的key的时候终止遍历
     * ---因为，那么说明后面的节点不可能比给定的key小了
     * */
    public List<TreeNode> less(int key) {
        ArrayList<TreeNode> list = new ArrayList<>();//存储符合条件的节点的集合
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        TreeNode curr = root;//树的根节点
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode pop = stack.pop();//出栈
                //处理值
                if (pop.key < key) {
                    list.add(curr);
                } else {
                    break;
                }
                curr = curr.right;
            }
        }
        return list;
    }

    /*
     * ===================================================================================
     * 方法作用：找到比指定key大的那些节点的值
     * 参数：指定的一个键key
     * return：返回储存符合条件的节点的集合
     * 方法实现：使用反中序遍历该二叉搜索树，并在处理值的时候，添加判断，如果符合条件，那么就将该节点存入集合当中
     * ---当然，根据二叉搜索树的特性还有优化算法效率，当发现节点的key小于给定的key的时候终止遍历
     * ---因为，那么说明后面的节点不可能比给定的key大了
     * */
    public List<TreeNode> prev(int key) {
        ArrayList<TreeNode> list = new ArrayList<>();//存储符合条件的节点的集合
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        TreeNode curr = root;//树的根节点
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.right;
            } else {
                TreeNode pop = stack.pop();//出栈
                //处理值
                if (pop.key < key) {
                    list.add(curr);
                } else {
                    break;
                }
                curr = curr.left;
            }
        }
        return list;
    }

    /*
     * ===================================================================================
     * 方法作用：找到比指定key1小，key2大的那些节点的值
     * 参数1：指定的一个键key1
     * 参数2：指定的key2
     * return：返回储存符合条件的节点的集合
     * 方法实现：使用中序遍历该二叉搜索树，并在处理值的时候，添加判断，如果符合条件，那么就将该节点存入集合当中
     * ---当然，根据二叉搜索树的特性还有优化算法效率，当发现节点的key大于给定的key的时候终止遍历
     * ---因为，那么说明后面的节点不可能比给定的key小了
     * */
    public List<TreeNode> bettwon(int key1, int key2) {
        ArrayList<TreeNode> list = new ArrayList<>();//存储符合条件的节点的集合
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        TreeNode curr = root;//树的根节点
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode pop = stack.pop();//出栈
                //处理值
                if (pop.key > key1 && pop.key < key2) {
                    list.add(curr);
                } else {
                    break;
                }
                curr = curr.right;
            }
        }
        return list;
    }
}
