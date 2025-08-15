import java.util.*;

public class TreeDistancesII {
    static int n;
    static ArrayList<ArrayList<Integer>> adj;
    static long[] distSum;        // Result array
    static int[] subtreeSize;     // Size of subtree

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        distSum = new long[n + 1];
        subtreeSize = new int[n + 1];

        // Step 1: First DFS to calculate subtree sizes and distSum[1]
        dfs1(1, -1, 0);

        // Step 2: Second DFS to reroot and fill all distSum[]
        dfs2(1, -1);

        for (int i = 1; i <= n; i++) {
            System.out.print(distSum[i] + " ");
        }
        sc.close();
    }

    static void dfs1(int node, int parent, int depth) {
        subtreeSize[node] = 1;
        distSum[1] += depth; // distance from root (1) to this node
        for (int nei : adj.get(node)) {
            if (nei != parent) {
                dfs1(nei, node, depth + 1);
                subtreeSize[node] += subtreeSize[nei];
            }
        }
    }

    static void dfs2(int node, int parent) {
        for (int nei : adj.get(node)) {
            if (nei != parent) {
                // Formula for rerooting
                distSum[nei] = distSum[node] + (n - 2 * subtreeSize[nei]);
                dfs2(nei, node);
            }
        }
    }
}
