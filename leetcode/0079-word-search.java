// 79. Word Search
// https://leetcode.com/problems/word-search/
// Difficulty: Medium

class Solution {
    int m, n;
    char[][] board;
    String word;
    int[][] directions = {{1,0}, {0,1}, {-1,0}, {0,-1}};

    boolean dfs(int x, int y, int idx, HashSet<Pair<Integer, Integer>> v) {
        if(idx >= word.length()) return true;
        for(var d : directions) {
            int nx = x + d[0];
            int ny = y + d[1];
            if(nx < 0 || ny < 0 || nx >= m || ny >= n || v.contains(new Pair(nx, ny)))
                continue;
            if(board[nx][ny] == word.charAt(idx)) {
                v.add(new Pair(nx, ny));
                if(dfs(nx, ny, idx+1, v)) return true;
                v.remove(new Pair(nx, ny));
            }
        }
        return false;
    }

    public boolean exist(char[][] _board, String _word) {
        board = _board;
        word = _word;
        m = board.length;
        n = board[0].length;

        List<int[]> startP = new ArrayList<>();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(board[i][j] == word.charAt(0)) startP.add(new int[]{i,j});
            }
        }
        for(var sp : startP) {
            HashSet<Pair<Integer, Integer>> v = new HashSet<>();

            v.add(new Pair(sp[0], sp[1]));
            if(dfs(sp[0], sp[1], 1, v)) {
                return true;
            }
        }
        return false;
    }
}
