package dsa.graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DFS {
    private static void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[]  vis, List<Integer> list) {
        list.add(node);
        vis[node]=true;
        for(Integer it:adj.get(node)){
            if(!vis[it]){
                dfs(it,adj,vis,list);
            }
        }
    }

    private static List<Integer> dfsOfGraph(int v, ArrayList<ArrayList<Integer>> adj, int start) {
        boolean vis[] = new boolean[v+1];
        vis[start]=true; //or mention start index
        List<Integer> list = new ArrayList<>();
        dfs(start,adj,vis,list);
        return list;

    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(Arrays.asList()));
        adj.add(new ArrayList<>(Arrays.asList(2,3)));
        adj.add(new ArrayList<>(Arrays.asList(1,5,6)));
        adj.add(new ArrayList<>(Arrays.asList(1,4,7)));
        adj.add(new ArrayList<>(Arrays.asList(3,8)));
        adj.add(new ArrayList<>(Arrays.asList(2)));
        adj.add(new ArrayList<>(Arrays.asList(2)));
        adj.add(new ArrayList<>(Arrays.asList(3,8)));
        adj.add(new ArrayList<>(Arrays.asList(4,7)));


        //int src = 0;
        List<Integer> ans = dfsOfGraph(8,adj,1);
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }
}
