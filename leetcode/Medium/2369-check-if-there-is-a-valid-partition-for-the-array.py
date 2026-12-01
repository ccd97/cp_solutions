# 2369. Check if There is a Valid Partition For The Array
# https://leetcode.com/problems/check-if-there-is-a-valid-partition-for-the-array/
# Difficulty: Medium

class Solution:
    def validPartition(self, nums: list[int]) -> bool:

        @lru_cache(maxsize=None)
        def solve(idx):
            if idx == len(nums)-1:
                return True

            result = False
            
            # case 1
            if idx + 2 < len(nums) and nums[idx+1] == nums[idx+2]:
                result = result or solve(idx+2)

            # case 2 & 3
            if idx + 3 < len(nums):
                if nums[idx+1] == nums[idx+2] and nums[idx+2] == nums[idx+3]:
                    result = result or solve(idx+3)
                if nums[idx+1] + 1 == nums[idx+2] and nums[idx+2] + 1 == nums[idx+3]:
                    result = result or solve(idx+3)
                

            return result

        return solve(-1)
