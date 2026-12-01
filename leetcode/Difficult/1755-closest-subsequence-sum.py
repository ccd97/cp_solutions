# 1755. Closest Subsequence Sum
# https://leetcode.com/problems/closest-subsequence-sum/
# Difficulty: Difficult

class Solution:
    def minAbsDifference(self, nums: list[int], goal: int) -> int:
        n = len(nums)
        set0, set1 = nums[:n//2], nums[n//2:]
        sset0, sset1 = set(), set()

        def calc(setno, idx, currsum):
            if idx == len(set1 if setno else set0):
                if setno:
                    sset1.add(currsum)
                else:
                    sset0.add(currsum)
                return

            calc(setno, idx+1, currsum + (set1[idx] if setno else set0[idx]))
            calc(setno, idx+1, currsum)                

        calc(0, 0, 0)
        calc(1, 0, 0)

        sset0, sset1 = sorted(sset0), sorted(sset1)
        if len(sset0) > len(sset1):
            sset0, sset1 = sset1, sset0

        result = abs(goal)
        
        for sm in sset0:
            tofind = goal - sm
            idx = bisect.bisect_left(sset1, tofind)
            
            if idx >= len(sset1):
                result = min(result, abs(sm + sset1[-1] - goal))
            else:
                result = min(result, abs(sm + sset1[idx] - goal))
                if idx > 0:
                    result = min(result, abs(sm + sset1[idx - 1] - goal))

        return result
