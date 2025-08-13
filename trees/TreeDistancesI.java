// package trees;

import java.util.ArrayList;
import java.util.Scanner;
public class TreeDistancesI {
    static int[][] height;
    static ArrayList<ArrayList<Integer>> adj;
    // static int findHeight(int node, int parent){
        
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n-1; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            // adj.get(v).add(u);
        }
        height = new int[n+1][2];

        sc.close();
    }
}
