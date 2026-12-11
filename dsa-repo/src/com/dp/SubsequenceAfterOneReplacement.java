package com.dp;
/*
3983. Subsequence After One Replacement

You are given two strings s and t consisting of lowercase English letters.

You may choose at most one index in s and replace the character at that index with any lowercase English letter.

Return true if it is possible to make s a subsequence of t; otherwise, return false.



Example 1:

Input: s = "cat", t = "chat"

Output: true

Explanation:

Replace s[1] from 'a' to 'h'. The resulting string is "cht".
"cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

TC : o(m+n)
SC: o(1)
 */
public class SubsequenceAfterOneReplacement {

    public static void main(String[] args) {
        System.out.println(new SubsequenceAfterOneReplacement().canMakeSubsequence("cat","chat"));
    }
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
                m = t.length();
        if (n > m) {
            return false;
        }

        int a = -1;
        int b = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            while (b + 1 < m && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            while (a + 1 < m && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= m) {
                return false;
            }
        }

        return true;
    }
}
