import java.util.LinkedList;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/11/28 13:50
 * @Description: TODO
 */
public class LeetCode297 {

    List<List<Integer>> res = new LinkedList<>();
    LinkedList<Integer> path = new LinkedList<>();

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        traverse(graph, 0);
        return res;
    }

    private void traverse(int[][] graph, int s){
        path.addLast(s);
        int n = graph.length;
        if(s == n-1){
            res.add(new LinkedList<>(path));
            path.removeLast();
            return;
        }
        // 递归每个相邻节点
        for(int v : graph[s]){
            traverse(graph, v);
        }
        path.removeLast();
    }

    public static void main(String[] args) {
        int[][] graph = {{1,2}, {3}, {3}, {}};
        for(int v : graph[0]){
            System.out.print(v + " ");
        }
        LeetCode297 leetCode297 = new LeetCode297();
        leetCode297.allPathsSourceTarget(graph);

    }
}
