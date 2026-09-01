// 36. Valid Sudoku
// https://leetcode.com/problems/valid-sudoku/
// Difficulty: Medium

class Solution {

    public boolean isValid(String s) {
        HashSet<Character> hs = new HashSet<>();
        for(var c : s.toCharArray()) {
            if(c == '.') continue;
            if(hs.contains(c)) return false;
            hs.add(c);
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<9; i++) {
            String s1 = "";
            String s2 = "";
            for(int j=0; j<9; j++) {
                s1 += board[i][j];
                s2 += board[j][i];
            }
            if(!isValid(s1) || !isValid(s2)) return false;
        }
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                int sx = i*3, sy = j*3;
                String s1 = "";
                s1 += board[sx][sy] + "" + board[sx][sy+1] + "" + board[sx][sy+2];
                s1 += board[sx+1][sy] + "" + board[sx+1][sy+1] + "" + board[sx+1][sy+2];
                s1 += board[sx+2][sy] + "" + board[sx+2][sy+1] + "" + board[sx+2][sy+2];
                if(!isValid(s1)) return false;
            }
        }
        return true;
    }
}
