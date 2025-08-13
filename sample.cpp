#include <iostream>
#include <vector>

using namespace std;

int dfs(vector<vector<int>>& adj, int parent, int node, int step) {
    int sum = 0;
    for (int child : adj[node]) {
        if (child == parent) continue;
        sum += dfs(adj, node, child, step + 1);
    }
    return sum + step;
}

int main() {
    int n;
    cin >> n;

    vector<vector<int>> adj(n + 1);  // 1-based indexing

    for (int i = 0; i < n - 1; i++) {
        int u, v;
        cin >> u >> v;
        adj[u].push_back(v);
        adj[v].push_back(u);
    }

    for (int i = 1; i <= n; i++) {
        cout << dfs(adj, -1, i, 0) << " ";
    }

    cout << endl;
    return 0;
}
