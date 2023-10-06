import java.util.Stack;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-06
 * Time: 17:27
 */
/*
* 20. 有效的括号
提示
简单
4.2K
相关企业
给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。

有效字符串需满足：

左括号必须用相同类型的右括号闭合。
左括号必须以正确的顺序闭合。
每个右括号都有一个对应的相同类型的左括号。


示例 1：

输入：s = "()"
输出：true
示例 2：

输入：s = "()[]{}"
输出：true
示例 3：

输入：s = "(]"
输出：false
* */
public class Solution {//来自力扣20题
    /*
     * 思路的构建：因为有效的括号字符串，一个(或者[或者{一定有对应的}或者]或者),而且其对应的顺序也是有规则的
     * ---如([)]，这样的测试用例是行不通的，所以，我们可以使用栈，遇到(,[,{左括号，就添加其对应的右括号),],}
     * ---在栈中，当继续往后走，遇到),],}右括号的时候，就与栈顶元素进行比较，如果相等，那么说明这对括号是有效的
     * ---如果不相等，那么说明这对括号是无效的
     * ---另外要注意的是：由于遇到(,[,{括号后才弹栈，如果遇到)(的测试用例，我们可以保证弹栈的要求是栈非空
     * ---否则就会直线空指针异常
     * */
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();//创建栈空间
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else {
                if (!stack.isEmpty() && c == stack.peek()) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
