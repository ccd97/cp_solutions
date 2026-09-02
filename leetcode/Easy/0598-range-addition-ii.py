# 598. Range Addition II
# https://leetcode.com/problems/range-addition-ii/
# Difficulty: Easy

class Solution:
    def maxCount(self, m: int, n: int, ops: List[List[int]]) -> int:
        mx = m
        my = n
        for o in ops:
            mx = min(mx, o[0])
            my = min(my, o[1])
        return mx*my
