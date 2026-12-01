# 398. Random Pick Index
# https://leetcode.com/problems/random-pick-index/
# Difficulty: Medium

class Solution:

    def __init__(self, nums: List[int]):
        self.mp = defaultdict(list)
        for i,num in enumerate(nums):
            self.mp[num].append(i)

    def pick(self, target: int) -> int:
        sz = len(self.mp[target])
        return self.mp[target][random.randint(0, sz-1)]
        


# Your Solution object will be instantiated and called as such:
# obj = Solution(nums)
# param_1 = obj.pick(target)
