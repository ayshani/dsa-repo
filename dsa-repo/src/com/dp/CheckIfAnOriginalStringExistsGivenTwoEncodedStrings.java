package com.dp;

import java.util.Arrays;

/*
2060. Check if an Original String Exists Given Two Encoded Strings

An original string, consisting of lowercase English letters, can be encoded by the following steps:

Arbitrarily split it into a sequence of some number of non-empty substrings.
Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as a numeric string).
Concatenate the sequence as the encoded string.
For example, one way to encode an original string "abcdefghijklmnop" might be:

Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes ["ab", "12", "1", "p"].
Concatenate the elements of the sequence to get the encoded string: "ab121p".
Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive), return true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return false.

Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.



Example 1:

Input: s1 = "internationalization", s2 = "i18n"
Output: true
Explanation: It is possible that "internationalization" was the original string.
- "internationalization"
  -> Split:       ["internationalization"]
  -> Do not replace any element
  -> Concatenate:  "internationalization", which is s1.
- "internationalization"
  -> Split:       ["i", "nternationalizatio", "n"]
  -> Replace:     ["i", "18",                 "n"]
  -> Concatenate:  "i18n", which is s2

TC : o(mnd * 10^d)
SC: o(mn * 10^d)
 */
public class CheckIfAnOriginalStringExistsGivenTwoEncodedStrings {

    private int[][][][] f;

    public static void main(String[] args) {
        System.out.println(new CheckIfAnOriginalStringExistsGivenTwoEncodedStrings().possiblyEquals(
                "internationalization", "i18n"
        ));
    }

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length(),
                n = s2.length();
        f = new int[m + 1][n + 1][2][1000];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(f[i][j][k], -1);
                }
            }
        }
        return dfs(0, 0, 0, 0, s1, s2);
    }

    private boolean dfs(
            int i,
            int j,
            int which,
            int rest,
            String s1,
            String s2
    ) {
        int m = s1.length(),
                n = s2.length();

        if (f[i][j][which][rest] != -1) {
            return f[i][j][which][rest] == 1;
        }

        boolean result = false;

        if (which == 0) {
            if (j == n) {
                result = i == m && rest == 0;
            } else if (Character.isLetter(s2.charAt(j))) {
                if (rest == 0 && i != m && Character.isLetter(s1.charAt(i))) {
                    result =
                            s1.charAt(i) == s2.charAt(j)
                                    ? dfs(i + 1, j + 1, 0, 0, s1, s2)
                                    : false;
                } else {
                    result =
                            rest >= 1
                                    ? dfs(i, j + 1, 0, rest - 1, s1, s2)
                                    : dfs(i, j + 1, 1, 1, s1, s2);
                }
            } else {
                int x = 0,
                        k = j;
                while (k < n && Character.isDigit(s2.charAt(k))) {
                    x = x * 10 + (s2.charAt(k) - '0');
                    if (
                            (rest >= x && dfs(i, k + 1, 0, rest - x, s1, s2)) ||
                                    (rest < x && dfs(i, k + 1, 1, x - rest, s1, s2))
                    ) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        } else {
            if (i == m) {
                result = j == n && rest == 0;
            } else if (Character.isLetter(s1.charAt(i))) {
                if (rest == 0 && j != n && Character.isLetter(s2.charAt(j))) {
                    result =
                            s1.charAt(i) == s2.charAt(j)
                                    ? dfs(i + 1, j + 1, 0, 0, s1, s2)
                                    : false;
                } else {
                    result =
                            rest >= 1
                                    ? dfs(i + 1, j, 1, rest - 1, s1, s2)
                                    : dfs(i + 1, j, 0, 1, s1, s2);
                }
            } else {
                int x = 0,
                        k = i;
                while (k < m && Character.isDigit(s1.charAt(k))) {
                    x = x * 10 + (s1.charAt(k) - '0');
                    if (
                            (rest >= x && dfs(k + 1, j, 1, rest - x, s1, s2)) ||
                                    (rest < x && dfs(k + 1, j, 0, x - rest, s1, s2))
                    ) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        }

        f[i][j][which][rest] = result ? 1 : 0;
        return result;
    }
}
