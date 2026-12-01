# 2596. Check Knight Tour Configuration
# https://leetcode.com/problems/check-knight-tour-configuration/
# Difficulty: Medium

class Solution:
    def checkValidGrid(self, grid: list[list[int]]) -> bool:
        if grid[0][0] != 0:
            return False

        n = len(grid)

        dirs = [[1,2], [-1,2], [1,-2], [-1,-2], [2,1], [-2,1], [2,-1], [-2,-1]]

        def check(i,j, grid):
            curr = grid[i][j]
            if curr == n*n-1:
                return True
            
            result = False
            for d in dirs:
                x = i + d[0]
                y = j + d[1]
                if x >= 0 and y >= 0 and x < n and y < n and grid[x][y] == curr+1:
                    result = result or check(x,y,grid)
                    break
                
            return result
        
        return check(0,0, grid)
