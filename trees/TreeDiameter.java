// package trees;

import java.util.ArrayList;
import java.util.Scanner;
public class TreeDiameter {
    static int diameter = Integer.MIN_VALUE;
    static int helper(ArrayList<ArrayList<Integer>> adj, int node, int parent){
        int h1 = 0, h2 = 0;
        for(int x: adj.get(node)){
            if(x == parent)continue;
            int height = helper(adj, x, node);
            if(height > h1){
                h2 = h1;
                h1 = height;
            }else if(height > h2){
                h2 = height;
            }
        }
        
        int currD = h1+h2;
        diameter = Math.max(diameter, currD);
        int currH = Math.max(h1, h2);
        return currH+1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n-1; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        helper(adj, 1, -1);
        System.out.println(diameter);

        sc.close();
    }
}

// Example
// Input:

// 5
// 1 2
// 1 3
// 3 4
// 3 5
// Output:

// 3