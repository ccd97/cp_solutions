# 2529. Maximum Count of Positive Integer and Negative Integer
# https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
# Difficulty: Easy

import bisect

class Solution:
    def maximumCount(self, nums: list[int]) -> int:
        idxl = bisect.bisect_left(nums, 0) - 1
        idxr = bisect.bisect_right(nums, 0)
        lenl = 1 + idxl
        lenr = len(nums) - idxr
        return max(lenl, lenr)
