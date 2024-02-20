import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-20
 * Time: 15:45
 */
/*
* leetcode51-2 N皇后问题
按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。

n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。

每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。



示例 1：


输入：n = 4
输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
解释：如上图所示，4 皇后问题存在两个不同的解法。
示例 2：

输入：n = 1
输出：[["Q"]]

 *============================================================================================
 * 核心思想： - 回溯算法 - 递归算法
 * 解题递归参数前提条件：
 * 1.参数1：是表示要放入皇后所处的行数，因为在放皇后的时候当前行放入皇后就必须往其他行放入皇后，不能再向该行放入皇后
 * ---所以，参数1可以是行数，而列数用于循环
 * 2.参数2：要放入的皇后的个数
 * 3.参数3：表示棋盘的二维数组，该二维数组，皇后的位置为‘Q’，其他位置为‘.’，初始化全是‘.’
 * 4.参数4：记录列冲突的数组，
 * 5.参数5：记录主对角线冲突的数组，该数组中的对角线可以用i+j表示的大小区别
 * 6.参数6：记录副对角线冲突的数组，该数组中的对角线可以用n-1-(i-j)表示的大小区别
 * 7.参数7：收集满足条件棋盘放置的集合
 * =====================================================================================
 * 核心步骤：
 * ---1.首先，递归终止的条件就是当该放入的行数i==皇后的个数n的时候，说明皇后已经被放入完毕，有解
 * ---2.然后，以j=0为初始值遍历行数，并使用i和j判断此时i和j表示的位置是否处于冲突点，如果处于冲突那么就进入下一次循环
 * ---否则向下继续，
 * ---3.走到循环中，那么说明i和j的位置不与其他皇后冲突，那么我们在该位置放入皇后，也就是赋予‘Q’，
 * ---4.然后，将此i和j对应的列，主副对角线的冲突区域赋予true，
 * ---5.接着，进行递归放入下一个皇后，只需要在下一行i+1放入皇后递归即可
 * ---6.在递归后，无论成功放入皇后与否，我们都应该进行回溯算法，将i和j的位置恢复‘.’，并把其冲突区域赋予false
 * ==============================================================================================
* */
public class Leetcode51 {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new LinkedList<>();//存放满足条件的几种情况
        boolean[] ca = new boolean[n];//列冲突域
        boolean[] cb = new boolean[2 * n - 1];//主对角线冲突域
        boolean[] cc = new boolean[2 * n - 1];//副对角线冲突域
        char[][] cd = new char[n][n];//表示棋盘
        for (char[] chars : cd) {
            Arrays.fill(chars, '.');//棋盘全部初始化为'.'
        }
        dfs(0, n, cd, ca, cb, cc, res);
        return res;
    }

    private void dfs(int i, int n, char[][] cd, boolean[] ca, boolean[] cb, boolean[] cc, List<List<String>> res) {
        if (i == n) {
            //递归终止条件，所有皇后已经被全部放入
            List<String> list = new LinkedList<>();
            for (char[] chars : cd) {
                list.add(new String(chars));
            }
            res.add(list);//放入集合
            return;
        }
        for (int j = 0; j < n; j++) {
            //循环列放入皇后的位置
            if (ca[j] || cb[i + j] || cc[n - 1 - (i - j)]) {
                //如果当前i和j与其他皇后产生冲突，则进入下一次循环
                continue;
            }
            //走到这说明i和j的位置可以放入皇后
            cd[i][j] = 'Q';//放入皇后
            //把i和j位置对应的冲突域赋予true
            ca[j] = cb[i + j] = cc[n - 1 - (i - j)] = true;
            //递归放入下一个皇后
            dfs(i + 1, n, cd, ca, cb, cc, res);
            //回溯
            cd[i][j] = '.';//回溯，把i和j位置的皇后去掉
            ca[j] = cb[i + j] = cc[n - 1 - (i - j)] = false;
            //回溯完成
        }
    }

    public static void main(String[] args) {
        System.out.println(new Leetcode51().solveNQueens(4));
    }
}
