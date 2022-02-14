import java.util.ArrayList;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/12/4 12:21
 * @Description: TODO
 */
public class LeetCode1135 {
    public List<int[]> minCostConnectPoints(int[][] points) {
        int n = points.length;
        // 生成所有边及权重
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int xi = points[i][0], yi = points[i][1];
                int xj = points[j][0], yj = points[j][1];
                // 用坐标点在 points 中的索引表示坐标点
                edges.add(new int[] {
                        i, j, Math.abs(xi - xj) + Math.abs(yi - yj)
                });
            }
        }
        return edges;
    }

    class UF {
        private int count;
        private int[] parent;
        private int[] rank;

        public UF(int n){
            this.count = n;
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++){
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int x){
            while(x != parent[x]){
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        public boolean isConnected(int p, int q){
            return find(p) == find(q);
        }

        public void union(int p, int q){
            int rootP = find(p);
            int rootQ = find(q);
            if(rootP == rootQ) return;
            if(rank[rootP] > rank[rootQ]){
                parent[rootQ] = rootP;
            } else if(rank[rootP] < rank[rootQ]){
                parent[rootP] = rootQ;
            } else{
                parent[rootP] = rootQ;
                rank[rootQ] += 1;
            }
            count--;
        }
    }


    public static void main(String[] args) {
        LeetCode1135 leetCode1135 = new LeetCode1135();
        int[][] points = {{0,0}, {2,2}, {3,10}, {5, 2}, {7, 0}};
        List<int[]> ints = leetCode1135.minCostConnectPoints(points);
        for(int[] arr : ints){
            for(int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        int[][] grid = {{1,3,1}, {1,5,1}};
        System.out.println(grid.length + " " + grid[0].length);
    }
}
