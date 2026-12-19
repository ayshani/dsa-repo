package com.string.manipulation;
/*
1961. Check If String Is a Prefix of Array

Given a string s and an array of strings words, determine whether s is a prefix string of words.

A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.

Return true if s is a prefix string of words, or false otherwise.



Example 1:

Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.

TC ; o(min(n,m))
SC: o(1)
 */
public class CheckIfStringIsAPrefixOfArray {

    public static void main(String[] args) {
        System.out.println(new CheckIfStringIsAPrefixOfArray().isPrefixString("iloveleetcode",
                new String[]{"i","love","leetcode","apples"}));
    }
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}
