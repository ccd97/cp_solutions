# 152. Maximum Product Subarray
# https://leetcode.com/problems/maximum-product-subarray/
# Difficulty: Medium

class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        ans = max(nums)
        without_zeros = []
        i = 0
        while i < len(nums):
            curr = []
            while i < len(nums):
                if nums[i] == 0:
                    break
                curr.append(nums[i])
                i += 1
            if curr:
                without_zeros.append(curr)
            i += 1

        for l in without_zeros:
            neg = []
            for idx,ele in enumerate(l):
                if ele < 0:
                    neg.append(idx)

            result = reduce(lambda a,b: a*b, l, 1)
            if len(l) > 1 and neg:
                res2 = reduce(lambda a,b: a*b, l[neg[0]+1:], 1)
                res3 = reduce(lambda a,b: a*b, l[:neg[-1]], 1)
                result = max(result, res2, res3)

            ans = max(ans, result)

        return ans
