# 442. Find All Duplicates in an Array
# https://leetcode.com/problems/find-all-duplicates-in-an-array/
# Difficulty: Medium

class Solution:
    def findDuplicates(self, nums: List[int]) -> List[int]:
        result = []
        for idx, n in enumerate(nums):
            if nums[abs(n)-1] < 0:
                result.append(abs(n))
            else:
                nums[abs(n)-1] *= -1
        return result
