package com.string.manipulation;
/*
3561. Resulting String After Adjacent Removals

You are given a string s consisting of lowercase English letters.

You must repeatedly perform the following operation while the string s has at least two consecutive characters:

Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
Shift the remaining characters to the left to fill the gap.
Return the resulting string after no more operations can be performed.

Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.



Example 1:

Input: s = "abc"

Output: "c"

Explanation:

Remove "ab" from the string, leaving "c" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "c".

TC : o(n)
SC: o(n)
 */
public class ResultingStringAfterAdjacentRemovals {

    public static void main(String[] args) {
        System.out.println(new ResultingStringAfterAdjacentRemovals().resultingString("adcb"));
    }
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}
