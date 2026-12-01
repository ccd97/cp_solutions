# 861. Score After Flipping Matrix
# https://leetcode.com/problems/score-after-flipping-matrix/
# Difficulty: Medium

class Solution:
    def matrixScore(self, grid: list[list[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        rowFlip = set()
        for i, row in enumerate(grid):
            if row[0] == 0:
                rowFlip.add(i)
                grid[i][0] = 1

        for i in range(1, n):
            ones = 0
            for j in range(m):
                if j in rowFlip:
                    grid[j][i] = 1 - grid[j][i]
                if grid[j][i] == 1:
                    ones += 1
            if ones <= m//2:
                for j in range(m):
                    grid[j][i] = 1 - grid[j][i]

        answer = 0
        for i in range(m):
            for j in range(n):
                answer += grid[i][j] << (n-j-1)

        return answer
