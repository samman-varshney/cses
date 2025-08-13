// package trees;
import java.util.*;

public class TreeMatching {
    static ArrayList<ArrayList<Integer>> adj;
    static int[][] dp;

    static void dfs(int node, int parent) {
        int sum = 0;
        for (int child : adj.get(node)) {
            if (child == parent) continue;
            dfs(child, node);
            sum += Math.max(dp[child][0], dp[child][1]);
        }

        dp[node][0] = sum;

        for (int child : adj.get(node)) {
            if (child == parent) continue;
            int match = 1 + dp[child][0] + (sum - Math.max(dp[child][0], dp[child][1]));
            dp[node][1] = Math.max(dp[node][1], match);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            adj.get(a).add(b);
            adj.get(b).add(a); // undirected edge
        }

        dp = new int[n + 1][2]; // dp[i][0]: unmatched, dp[i][1]: matched
        dfs(1, 0); // root at 1, parent = 0 (nonexistent)

        System.out.println(Math.max(dp[1][0], dp[1][1]));
        sc.close();
    }
}
