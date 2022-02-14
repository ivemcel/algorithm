import java.util.LinkedList;

/**
 * @Author: ivem
 * @Date: 2022/1/20 11:17
 * @Description: TODO
 */
public class LeetCode257 {

    public static void main(String[] args) {
        LinkedList<String> path = new LinkedList<>();
        LinkedList<String> res = new LinkedList<>();
        path.addLast("1");
        path.addLast("2");
        path.addLast("5");
        System.out.println(String.join("->",path));
    }
}
