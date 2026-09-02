# 1538. Maximum Points You Can Obtain from Cards
# https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
# Difficulty: Medium

class Solution:
    def maxScore(self, cardPoints: List[int], k: int) -> int:
        n : int = len(cardPoints)
        cSum : List[int] = [0]
        for i in range(n):
            cSum.append(cSum[i] + cardPoints[i])
        maxSum : int = 0
        for i in range(k+1):
            maxSum = max(maxSum, cSum[i] + cSum[n] - cSum[n-k+i])

        return maxSum



# 0 1 3 6 10 15 21 22
