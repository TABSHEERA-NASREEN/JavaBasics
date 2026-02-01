package dsa.graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static ArrayList<Integer> bfsOfGraph(int v, ArrayList<ArrayList<Integer>> adj, int s) { // v- nbr of vertices and adj is adj list of graph
        ArrayList<Integer> bfs = new ArrayList<>();
        boolean[] vis = new boolean[v+1];
        Queue<Integer> q = new LinkedList<>();
        q.add(s); // s- start index
        vis[s]=true;
        while(!q.isEmpty()) {
            Integer node = q.poll();
            bfs.add(node);
            for(int it: adj.get(node)) {
                if(vis[it]==false) {
                    vis[it]=true;
                    q.add(it);
                }
            }
        }

        return bfs;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(Arrays.asList()));
        adj.add(new ArrayList<>(Arrays.asList(2,6)));
        adj.add(new ArrayList<>(Arrays.asList(1,3,4)));
        adj.add(new ArrayList<>(Arrays.asList(2)));
        adj.add(new ArrayList<>(Arrays.asList(2,5)));
        adj.add(new ArrayList<>(Arrays.asList(4,8)));
        adj.add(new ArrayList<>(Arrays.asList(1,7,9)));
        adj.add(new ArrayList<>(Arrays.asList(6,8)));
        adj.add(new ArrayList<>(Arrays.asList(5,7)));
        adj.add(new ArrayList<>(Arrays.asList(6)));
        //int src = 0;
        ArrayList<Integer> ans = bfsOfGraph(9,adj,1);
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }
}
