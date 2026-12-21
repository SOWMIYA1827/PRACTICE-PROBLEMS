
class Solution {

    public boolean possiblyEquals(String s1, String s2) {

        Boolean[][][] memo = new Boolean[41][41][2001];

        return dfs(s1, s2, 0, 0, 1000, memo);
    }

    public boolean dfs(String s1, String s2,
                       int i, int j, int diff,
                       Boolean[][][] memo) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (memo[i][j][diff] != null) {
            return memo[i][j][diff];
        }

        boolean result = false;

        // Process digits in s1
        if (i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j,
                        diff + num, memo)) {
                    result = true;
                    break;
                }
            }
        }

        // Process digits in s2
        if (!result && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1,
                        diff - num, memo)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 has extra hidden characters
        if (!result && diff > 1000 &&
            j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1,
                         diff - 1, memo);
        }

        // s2 has extra hidden characters
        if (!result && diff < 1000 &&
            i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j,
                         diff + 1, memo);
        }

        // Both strings are aligned
        if (!result && diff == 1000 &&
            i < s1.length() &&
            j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1,
                         diff, memo);
        }

        memo[i][j][diff] = result;

        return result;
    }
}
