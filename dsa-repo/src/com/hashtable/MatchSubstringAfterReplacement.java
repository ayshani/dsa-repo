package com.hashtable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
2301. Match Substring After Replacement

You are given two strings s and sub. You are also given a 2D character array mappings where
mappings[i] = [oldi, newi] indicates that you may perform the following operation any number of times:

Replace a character oldi of sub with newi.
Each character in sub cannot be replaced more than once.

Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings.
Otherwise, return false.

A substring is a contiguous non-empty sequence of characters within a string.



Example 1:

Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
Output: true
Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
Now sub = "l3e7" is a substring of s, so we return true.

Time complexity: O(q+nm) on average.

Preprocessing takes O(q) time. There are n−m+1=O(n) candidate substrings, each requiring at most m character checks,
and a hash table lookup takes O(1) time on average.

Space complexity: O(∣Σ∣+min(q,∣Σ∣^2)).
 */
public class MatchSubstringAfterReplacement {

    public static void main(String[] args) {
        System.out.println(new MatchSubstringAfterReplacement().matchReplacement(
              "fool3e7bar", "leet", new char[][]{{'e','3'},{'t','7'},{'t','8'}}
        ));
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                        s.charAt(i + j) != sub.charAt(j) &&
                                (!mapping.containsKey(sub.charAt(j)) ||
                                        !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
