import java.util.*;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-16
 * Time: 10:06
 */
/*
 * 关于哈夫曼树：
 * =============================================================================================
 * 哈夫曼树时满二叉树
 * =============================================================================================
 * 由于ASCLL表中的编码不经济，所有要采用更加经济的哈夫曼编码就需要使用哈夫曼树
 * ==============================================================================================
 * 哈夫曼树的构建过程：
 * 1.统计给定的字符串中，每个字符的出现的频率
 * 2.使用每个字符及其出现的频率(使用map集合储存)，创建好树的结点
 * 3.将每个结点放入优先级队列中，并且按照树的出现的频率从小到大进行排列
 * 4.以队列中元素的个数>=2作为循环的条件(为什么?因为要提取出树的根节点)，提取出优先级队列中前两个元素
 * ---并以两个元素的频率的和创建其父节点，并将其放入优先级队列中
 * 5.重复，4操作，直到循环结束，将队列中最后一个元素取出，作为哈夫曼树的根节点，哈弗曼树构建完成
 * ==============================================================================================
 * 哈夫曼树编码的操作方法：
 * ---通过深度优先搜索DFS从根节点遍历哈夫曼树，并给予其两个参数：参数1：当前结点(初始时是根节点) 参数2：编码(StringBuilder)
 * ---在DFS内部，我们定义一个sum表示哈夫曼树的总比特数，当当前结点是叶子结点的时候，sum就是当前结点的频率*其编码的长度
 * ---当前结点是非叶子结点的时候，我们就sum+=左子树和右子树的比特个数
 * ---然后，当递归开始回溯的时候，要将编码的最后一位进行删除，以便于进行其他叶子节点的编码(要注意编码为空)
 * ---最后，将sum返回
 * ===============================================================================================
 * 哈夫曼树解码的操作方法：
 * ---首先，定义i变量，以i变量到哈夫曼树编码的长度-1作为循环条件，开始进行判断
 * ---如果是0编码，那么就从树的根节点往左子树走，如果是1编码，那么就从树的根节点往右子树走
 * ---然后，进行判断，如果当前走到了叶子结点，那么就将该叶子结点的字符拼接到StringBuilder中
 * ---循环结束，将拼接后的字符串返回即可
 * */
public class HuffmanTree {
    /*
     * 类的作用：哈夫曼树的结点类
     * 类的属性：
     * 1.结点的数据(字符)ch
     * 2.结点的左孩子left
     * 3.结点的右孩子right
     * 4.结点的编码code
     * 5.结点字符出现的频率
     * 类的方法：
     * 1.以字符为参数创建结点的构造方法
     * 2.以字符，左右孩子创建结点的构造方法
     * 3.其他获取属性的成员方法
     * 4.其他设置属性的成员方法
     * 5.判断是否是叶子结点的成员方法
     * ===============================================================================================
     * */
    static class Node {
        Character ch;//字符
        int preq;//频率
        Node left;//左孩子
        Node right;//右孩子
        String code;//编码

        public Node() {
        }

        public Node(Character ch) {
            this.ch = ch;
        }

        public Node(Character ch, Node left, Node right) {
            this.ch = ch;
            this.left = left;
            this.right = right;
        }

        public Node(int preq, Node left, Node right) {
            this.preq = preq;
            this.left = left;
            this.right = right;
        }

        public int getPreq() {
            return preq;
        }

        public void setPreq(int preq) {
            this.preq = preq;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public boolean isLeaf() {
            return left == null;
        }

    }

    /*
     * 哈夫曼树的构建过程：
     * ==========================================================================================
     * */
    String str;//给定的字符串
    Node root = null;//哈夫曼树的根节点
    Map<Character, Node> map = new HashMap<>();//map集合收取字符及其出现的频率

    public HuffmanTree(String str) {
        this.str = str;
        //功能1：构建哈夫曼树
        //1.收集每个字符及其出现的频率在map集合中
        char[] chars = str.toCharArray();//字符数组
        for (char c : chars) {
            Node node = map.computeIfAbsent(c, Node::new);
            node.preq++;
        }
        //2.将map集合的值，按照其结点的频率排序放在优先级队列中
        Collection<Node> values = map.values();
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingInt(Node::getPreq));
        queue.addAll(values);
        //3.以优先级队列中元素个数>=0为循环条件，提取两个元素，并将其频率之和创建其父节点，放入优先级队列中
        while (queue.size() >= 2) {
            Node x = queue.poll();//获取频率最小的节点
            Node y = queue.poll();//获取频率第二小的结点
            queue.offer(new Node(x.preq + y.preq, x, y));
        }
        //4.循环结束提取出哈夫曼树的根节点
        root = queue.poll();
        //功能2：哈夫曼树编码
        int sum = dfs(root, new StringBuilder());
        System.out.println("哈夫曼树的总比特数：" + sum);
    }

    /*
    * 方法实现：深度优先搜索实现哈夫曼树编码和总比特数的统计
    * 参数1：当前结点
    * 参数2：当前结点的编码
    * return：哈夫曼树的总比特数
    * 方法实现：
    * ---通过深度优先搜索DFS从根节点遍历哈夫曼树，并给予其两个参数：参数1：当前结点(初始时是根节点) 参数2：编码(StringBuilder)
      ---在DFS内部，我们定义一个sum表示哈夫曼树的总比特数，当当前结点是叶子结点的时候，sum就是当前结点的频率*其编码的长度
      ---当前结点是非叶子结点的时候，我们就sum+=左子树和右子树的比特个数
      ---然后，当递归开始回溯的时候，要将编码的最后一位进行删除，以便于进行其他叶子节点的编码(要注意编码为空)
      ---最后，将sum返回
    * */
    private int dfs(Node node, StringBuilder stringBuilder) {
        int sum = 0;
        if (node.isLeaf()) {
            //如果是叶子结点，那么就将编码赋予结点，并更新sum比特数
            node.code = stringBuilder.toString();
            sum = node.preq * stringBuilder.length();
            System.out.println(node.ch + "编码:" + node.code);
        } else {
            //否则，就先遍历左子树，并给编码拼接“0”
            sum += dfs(node.left, stringBuilder.append("0"));
            //再遍历右子树，并给编码拼劲“1”
            sum += dfs(node.right, stringBuilder.append("1"));
        }
        //然后，递归回溯，将编码最后一位删除，便于下一个编码的构建
        if (stringBuilder.length() > 0) {
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }
        return sum;
    }

    /*
     * 方法作用：哈夫曼树的编码
     * 参数1：给定的哈夫曼树的字符串
     * return：返回哈夫曼树编码
     * 方法实现：
     * ---首先，将给定的字符串转换为字符数组
     * ---然后，遍历该字符数组，通过map集合提取出字符对应的结点，并通过结点提取出对应的编码
     * ---将上述提取的编码，使用StringBuilder拼接起来，并最后返回
     * =====================================================================================
     * */
    public String encode(String str) {
        char[] chars = str.toCharArray();//字符数组
        StringBuilder sb = new StringBuilder();//可变字符串
        for (char c : chars) {
            //遍历字符数组
            sb.append(map.get(c).getCode());//拼接
        }
        return sb.toString();//返回
    }

    /*
     * 方法作用：解码
     * 参数1：给定的哈夫曼树编码
     * return：返回解码后的原字符串
     * 方法实现：
     * ---首先，定义i变量，以i变量到哈夫曼树编码的长度-1作为循环条件，开始进行判断
     * ---如果是0编码，那么就从树的根节点往左子树走，如果是1编码，那么就从树的根节点往右子树走
     * ---然后，进行判断，如果当前走到了叶子结点，那么就将该叶子结点的字符拼接到StringBuilder中
     * ---循环结束，将拼接后的字符串返回即可
     * ===================================================================================
     * */
    public String decode(String code) {
        int i = 0;//i变量
        Node node = root;//从根节点出发
        StringBuilder sb = new StringBuilder();//可变字符串
        while (i < code.length()) {
            //以给定的编码作为循环条件
            if (!node.isLeaf()) {
                //如果是非叶子节点
                if (code.charAt(i) == '0') {
                    //如果为0，那么往左子树走
                    node = node.left;
                }
                if (code.charAt(i) == '1') {
                    //如果为1，那么往右子树走
                    node = node.right;
                }
                i++;
            }
            if (node.isLeaf()) {
                //如果node是叶子结点，那么就拼接字符
                sb.append(node.ch);
                //复位根节点
                node = root;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        HuffmanTree hf = new HuffmanTree("abbccccccc");
        //   new HuffmanTree("aabbccc");
        System.out.println("哈夫曼树编码:" + hf.encode("abbccccccc"));
        System.out.println("哈夫曼树解码:" + hf.decode("0001011111111"));
    }
}
