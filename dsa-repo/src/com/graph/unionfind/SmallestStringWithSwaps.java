package com.graph.unionfind;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/*
1202. Smallest String With Swaps

You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates
2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.



Example 1:

Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination:
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"

 */
public class SmallestStringWithSwaps {

    int[] parent ;
    int[] rank;

    public static void main(String[] args) {
        System.out.println(new SmallestStringWithSwaps().smallestStringWithSwaps(
                "dcab", List.of(List.of(0,3), List.of(1,2))
        ));
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
        }

        for(List<Integer> v : pairs){
            union(v.get(0),v.get(1));
        }

        for(int i=0;i<n;i++){
            parent[i] = find(parent[i]);
        }

        HashMap<Integer, ArrayList<Character>> map = new HashMap<>();

        for(int i=0;i<n;i++){
            ArrayList<Character> lst = map.getOrDefault(parent[i],new ArrayList<Character>());
            lst.add(s.charAt(i));
            map.put(parent[i],lst);
        }

        for(ArrayList<Character> a : map.values()){
            Collections.sort(a,(x, y)-> y-x);
        }

        char[] ch = new char[n];

        for(int i=0;i<n;i++){
            ch[i] = map.get(parent[i]).remove(map.get(parent[i]).size()-1);
        }
        return new String(ch);
    }

    void union(int x, int y){
        int fx = find(x);
        int fy = find(y);

        if(fx==fy)
            return;

        if(rank[fx] > rank[fy])
            parent[fy] = fx;
        else if(rank[fy] > rank[fx])
            parent[fx] = fy;
        else{
            parent[fx] = fy;
            rank[fy]++;
        }
    }

    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
