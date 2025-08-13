import java.util.*;

public class TreeDistancesII {
    static HashMap<String,int[]> dp;
    static int[] dfs(ArrayList<ArrayList<Integer>> adj, int parent, int node, int step, HashMap<String,int[]> dp){
        String key = parent+","+node;
        if(dp.containsKey(key)){
            int sum = dp.get(key)[0];
            int descend = dp.get(key)[1];
            return new int[]{(step-1)*descend + sum, descend};
        }
        int sum =0, descend = 0;
        for(int child: adj.get(node)){
            if(child == parent)continue;
            int[] res = dfs(adj, node, child, step+1, dp);
            sum += res[0];
            descend += res[1];
        }
        dp.put(key, new int[]{(step+sum) - ((descend+1)*step), descend+1});
        return new int[]{sum+step,descend+1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++)
            adj.add(new ArrayList<>());
        
        for(int i=0; i<n-1; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dp = new HashMap<>();
        for(int i=1; i<=n; i++){
           System.out.print(dfs(adj, -1, i, 0, dp)[0]); 
        }
        System.out.println();
        sc.close();
    }
}
// Input:

// 5
// 1 2
// 1 3
// 3 4
// 3 5
// Output:

// 6 9 5 8 8