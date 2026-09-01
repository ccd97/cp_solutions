# 238. Product of Array Except Self
# https://leetcode.com/problems/product-of-array-except-self/
# Difficulty: Medium

class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        zeros = 0
        prodAll = 1
        prodNonZero = 1
        for n in nums:
            prodAll *= n
            if n != 0:
                prodNonZero *= n
            else:
                zeros += 1
        result = []
        for n in nums:
            if n == 0 and zeros == 1:
                result.append(prodNonZero)
            elif n == 0:
                result.append(0)
            else:
                result.append(prodAll//n)
        return result
