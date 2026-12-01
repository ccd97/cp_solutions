# 334. Increasing Triplet Subsequence
# https://leetcode.com/problems/increasing-triplet-subsequence/
# Difficulty: Medium

class Solution:
    def increasingTriplet(self, nums: list[int]) -> bool:
        tail = [nums[0]]
        ln = 1

        for i in range(1, len(nums)):
            idx = -1
            for j in range(ln):
                if nums[i] <= tail[ln-1-j]:
                    idx = ln-1-j
            
            if idx == -1:
                tail.append(nums[i])
                ln += 1
                if ln >= 3:
                    return True
            else:
                tail[idx] = nums[i]
        

        return False
