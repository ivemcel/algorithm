import java.util.*;
import java.util.Stack;

/**
 * @Author: ivem
 * @Date: 2022/1/30 19:30
 * @Description: TODO
 */
public class LeetCode402 {

    public static String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();
        for(char c : num.toCharArray()){
            // 只要k>0且当前元素比栈顶的小，则栈顶出栈，k--
            while(k > 0 && !stack.isEmpty() && c < stack.peek()){
                stack.pop();
                k--;
            }
            // 当前的字符不是"0"或栈非空就把当前字符入栈
            if(c != '0' || !stack.isEmpty()){
                stack.push(c);
            }
        }
        // 如果还没删够，从stack继续删，直到k=0
        while(k > 0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.insert(0,stack.pop());
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {
        String num = "1432219";
        int k = 3;
        System.out.println(LeetCode402.removeKdigits(num, k));
    }
}
