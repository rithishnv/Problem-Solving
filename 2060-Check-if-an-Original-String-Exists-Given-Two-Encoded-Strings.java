class Solution {
    Set<String> visited = new HashSet<>();
    public boolean possiblyEquals(String s1, String s2) {
        visited.clear();
        return dfs(s1, s2, 0, 0, 0);
    }
    public boolean dfs(String s1, String s2,int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        String key = i + "," + j + "," + diff;
        if (!visited.add(key)) {
            return false;
        }
        int number = 0;
        for (int p = i; p < s1.length()
                && Character.isDigit(s1.charAt(p)); p++) {
            number = number * 10 + s1.charAt(p) - '0';
            if (dfs(s1, s2, p + 1, j, diff + number)) {
                return true;
            }
        }
        number = 0;
        for (int p = j; p < s2.length()
                && Character.isDigit(s2.charAt(p)); p++) {
            number = number * 10 + s2.charAt(p) - '0';
            if (dfs(s1, s2, i, p + 1, diff - number)) {
                return true;
            }
        }
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            return dfs(s1, s2, i, j + 1, diff - 1);
        }
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            return dfs(s1, s2, i + 1, j, diff + 1);
        }
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            return dfs(s1, s2, i + 1, j + 1, 0);
        }
        return false;
        
    }
}