import java.util.*;
public class Subordinates {
    static int helper(ArrayList<ArrayList<Integer>> adj, int emp, int[] res){
        int sub = 0;
        for(int x: adj.get(emp)){
            sub += helper(adj, x, res);
        }
        res[emp] = sub;
        return sub+1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n-1; i++){
            int boss = sc.nextInt();
            adj.get(boss).add(i+2);
        }
        int[] res = new int[n+1];
        helper(adj, 1, res);
        for(int i=1; i<=n; i++){
            System.out.print(res[i]+" ");
        }
        System.out.println();
        sc.close();
    }
}
// Example
// Input:

// 5
// 1 1 2 3
// Output:

// 4 1 1 0 0