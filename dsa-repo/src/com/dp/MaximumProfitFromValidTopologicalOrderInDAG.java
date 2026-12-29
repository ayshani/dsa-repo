package com.dp;
/*
3530. Maximum Profit from Valid Topological Order in DAG

You are given a Directed Acyclic Graph (DAG) with n nodes labeled from 0 to n - 1, represented by a 2D array edges, where edges[i] = [ui, vi] indicates a directed edge from node ui to vi. Each node has an associated score given in an array score, where score[i] represents the score of node i.

You must process the nodes in a valid topological order. Each node is assigned a 1-based position in the processing order.

The profit is calculated by summing up the product of each node's score and its position in the ordering.

Return the maximum possible profit achievable with an optimal topological order.

A topological order of a DAG is a linear ordering of its nodes such that for every directed edge u → v, node u comes before v in the ordering.



Example 1:

Input: n = 2, edges = [[0,1]], score = [2,3]

Output: 8

Explanation:

Node 1 depends on node 0, so a valid order is [0, 1].
The maximum total profit achievable over all valid topological orders is 2 + 6 = 8.

TC : o(n * 2^n)
SC: o(2^n)
 */
public class MaximumProfitFromValidTopologicalOrderInDAG {

    public static void main(String[] args) {
        System.out.println(new MaximumProfitFromValidTopologicalOrderInDAG().maxProfit(
                2, new int[][]{{0,1}}, new int[]{2,3}
        ));
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] f = new int[1 << n];
        java.util.Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < 1 << n; ++s) {
            if (f[s] == -1) {
                continue;
            }
            int pos = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; ++v) {
                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
                    continue;
                }
                int t = s | (1 << v);
                f[t] = Math.max(f[t], f[s] + pos * score[v]);
            }
        }
        return f[(1 << n) - 1];
    }
}
