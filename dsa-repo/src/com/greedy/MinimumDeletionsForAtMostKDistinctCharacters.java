package com.greedy;

import java.util.Arrays;

/*
3545. Minimum Deletions for At Most K Distinct Characters

You are given a string s consisting of lowercase English letters, and an integer k.

Your task is to delete some (possibly none) of the characters in the string so that the number of distinct
characters in the resulting string is at most k.

Return the minimum number of deletions required to achieve this.



Example 1:

Input: s = "abc", k = 2

Output: 1

Explanation:

s has three distinct characters: 'a', 'b' and 'c', each with a frequency of 1.
Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from the string.
For example, removing all occurrences of 'c' results in at most k distinct characters. Thus, the answer is 1.

TC : o(n)
SC: o(1)
 */
public class MinimumDeletionsForAtMostKDistinctCharacters {

    public static void main(String[] args) {
        System.out.println(new MinimumDeletionsForAtMostKDistinctCharacters().minDeletion(
                "abc", 2
        ));
    }
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
        }

        Arrays.sort(count);
        int sum =0;
        for(int i=0;i<26-k;i++){
            sum += count[i];
        }
        return sum;
    }
}
