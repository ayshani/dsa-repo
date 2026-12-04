package com.string.manipulation;
/*
3884. First Matching Character From Both Ends

You are given a string s of length n consisting of lowercase English letters.

Return the smallest index i such that s[i] == s[n - i - 1].

If no such index exists, return -1.



Example 1:

Input: s = "abcacbd"

Output: 1

Explanation:

At index i = 1, s[1] and s[5] are both 'b'.

No smaller index satisfies the condition, so the answer is 1.

TC : o(n)
SC: (1)
 */
public class FirstMatchingCharacterFromBothEnds {

    public static void main(String[] args) {
        System.out.println(new FirstMatchingCharacterFromBothEnds().firstMatchingIndex("abcacbd"));
    }
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}
