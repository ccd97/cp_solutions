# 74. Search a 2D Matrix
# https://leetcode.com/problems/search-a-2d-matrix/
# Difficulty: Medium

class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        m = len(matrix)
        n = len(matrix[0])

        def getval(pos):
            x = pos // n
            y = pos % n
            return matrix[x][y]

        lo = 0
        hi = m*n-1

        while lo <= hi:
            mid = lo + (hi-lo)//2
            val = getval(mid)
            if val == target:
                return True
            elif val < target:
                lo = mid + 1
            elif val > target:
                hi = mid - 1

        return False
