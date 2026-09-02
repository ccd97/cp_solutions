# 4162. Minimum Number of Operations to Have Distinct Elements
# https://leetcode.com/problems/minimum-number-of-operations-to-have-distinct-elements/
# Difficulty: Medium

class Solution:
    def minOperations(self, nums: List[int]) -> int:
        mp = defaultdict(list)
        for i,n in enumerate(nums):
            mp[n].append(i)
        mx = -1
        for v in mp.values():
            if len(v) > 1:
                mx = max(mx, v[-2])
        mx += 1
        result = math.ceil(mx/3)
        return result
