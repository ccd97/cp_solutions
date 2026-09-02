# 79. Word Search
# https://leetcode.com/problems/word-search/
# Difficulty: Medium

class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:

        m = len(board)
        n = len(board[0])

        dir = [[1,0],[0,1],[-1,0],[0,-1]]
        visited = set()

        def dfs(x,y,k):
            if board[x][y] != word[k]:
                return False
            if k == len(word)-1:
                return True
            visited.add((x,y))
            for d in dir:
                if x+d[0]>=0 and x+d[0]<m and y+d[1]>=0 and y+d[1]<n and (x+d[0], y+d[1]) not in visited:
                    if dfs(x+d[0], y+d[1], k+1):
                        return True

            visited.remove((x,y))
            return False

        for x in range(m):
            for y in range(n):
                if dfs(x,y,0):
                    return True


        return False
