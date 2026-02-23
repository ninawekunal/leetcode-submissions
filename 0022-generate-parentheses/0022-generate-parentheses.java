class Solution {
    List<String> res = new ArrayList();
    public List<String> generateParenthesis(int n) {
        dfs(n, 0, 0, new StringBuilder());
        return res;
    }
    private void dfs(int n, int openUsedSoFar, int closeUsedSoFar, StringBuilder path) {
        // Base case
        if (path.length() == 2*n) {
            res.add(path.toString());
            return;
        }

        // Choice 1: Add an opening bracket
        // When can we add an opening bracket? -> When no. openings < n
        if (openUsedSoFar < n) {
            path.append("(");
            dfs(n, openUsedSoFar + 1, closeUsedSoFar, path);
            path.deleteCharAt(path.length() - 1);
        }
        // Choice 2: Add a closing bracket
        // When? closeUsedSoFar < openUsedSoFar
        if (closeUsedSoFar < openUsedSoFar) {
            path.append(")");
            dfs(n, openUsedSoFar, closeUsedSoFar + 1, path);
            path.deleteCharAt(path.length() - 1);
        }
    }
}