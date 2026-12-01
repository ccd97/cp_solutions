# 1647. Minimum Deletions to Make Character Frequencies Unique
# https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/
# Difficulty: Medium

from collections import defaultdict

class Solution:
    def minDeletions(self, s: str) -> int:
        count = defaultdict(int)
        for ch in s:
            count[ch] += 1
        cntArr = []
        for val in count.values():
            cntArr.append(val)
        cntArr.sort(reverse=True)

        diff = 0
        for i in range(1, len(cntArr)):
            while cntArr[i] > 0 and cntArr[i] >= cntArr[i - 1]:
                cntArr[i] -= 1
                diff += 1

        return diff
