import java.util.LinkedList;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/11/28 16:49
 * @Description: TODO
 */
public class LeetCode207 {

    boolean[] visited;
    boolean[] onPath;
    boolean hasCycle = false;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = buildGraph(numCourses, prerequisites);
        visited = new boolean[numCourses];
        onPath = new boolean[numCourses];
        // 遍历图中所有节点
        for(int i = 0; i < numCourses; i++){
            traverse(graph, i);
        }
        return !hasCycle;
    }
    public void traverse(List<Integer>[] graph, int s){
        if(onPath[s]){
            hasCycle = true;
        }
        if(visited[s] || hasCycle) return;
        visited[s] = true;
        onPath[s] = true;
        for(int t : graph[s]){
            traverse(graph, t);
        }
        onPath[s] = false;
    }

    // 将输入的二维数组转为邻接表形式存储
    public static List<Integer>[] buildGraph(int numCourses, int[][] prerequisites){
        // 图中共有numCourses个节点
        List<Integer>[] graph = new LinkedList[numCourses];
        for(int i = 0; i < numCourses; i++){
            graph[i] = new LinkedList<>();
        }
        for(int[] edge : prerequisites){
            int from = edge[0];
            int to = edge[1];
            graph[from].add(to);
        }
        return graph;
    }

    public static void main(String[] args) {
        int numCourses = 5;
        int[][] prerequisites = {{1,4},{2,4},{3,1},{3,2}};
        //int[][] prerequisites = {{0,1},{1,0}};
        List<Integer>[] graph = buildGraph(numCourses, prerequisites);
        for (List<Integer> e : graph) {
            System.out.print(e + " ");
        }
        LeetCode207 leetCode207 = new LeetCode207();
        leetCode207.canFinish(numCourses, prerequisites);


    }
}
