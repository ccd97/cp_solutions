# 128. Longest Consecutive Sequence
# https://leetcode.com/problems/longest-consecutive-sequence/
# Difficulty: Medium

class Solution:

    class DSU:

        def __init__(self, n:int):
            self.parent = [i for i in range(n)]

        def find(self, x:int) -> int:
            if self.parent[x] == x:
                return x
            else:
                self.parent[x] = self.find(self.parent[x])
                return self.parent[x]

        def union(self, x:int, y:int):
            x = self.find(x)
            y = self.find(y)
            self.parent[y] = x

        def findMax(self) -> int:
            gcount = {}
            mx = 0
            for g in self.parent:
                g = self.find(g)
                gcount[g]  = gcount.get(g, 0) + 1
                mx = max(mx, gcount[g])
            return mx

    def longestConsecutive(self, nums: List[int]) -> int:
        mp = {}
        for i in range(len(nums)):
            mp[nums[i]] = i

        dsu = self.DSU(len(nums))

        for k,v in mp.items():
            if k+1 in mp:
                dsu.union(v, mp[k+1])
            if k-1 in mp:
                dsu.union(v, mp[k-1])

        return dsu.findMax()
