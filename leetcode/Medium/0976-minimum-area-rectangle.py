# 976. Minimum Area Rectangle
# https://leetcode.com/problems/minimum-area-rectangle/
# Difficulty: Medium

class Solution:
    def minAreaRect(self, points: List[List[int]]) -> int:
        result = float('inf')
        spoints = set()
        for p in points:
            spoints.add((p[0], p[1]))
        for x1,y1 in points:
            for x2,y2 in points:
                if x1 == x2 or y1==y2:
                    continue
                if (x1,y2) in spoints and (x2,y1) in spoints:
                    result = min(result, abs(x1-x2)*abs(y1-y2))
        return result if result != float('inf') else 0
