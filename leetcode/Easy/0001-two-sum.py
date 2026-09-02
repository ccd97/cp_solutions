# 1. Two Sum
# https://leetcode.com/problems/two-sum/
# Difficulty: Easy

class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        idxMp = {nums[i]:i for i in range(len(nums))}
        for i in range(len(nums)):
            secondNum = target - nums[i]
            if secondNum in idxMp and i != idxMp[secondNum]:
                return [i, idxMp[secondNum]]
