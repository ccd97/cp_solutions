# 692. Top K Frequent Words
# https://leetcode.com/problems/top-k-frequent-words/
# Difficulty: Medium

class Solution:
    def topKFrequent(self, words: List[str], k: int) -> List[str]:
        count = {}
        for word in words:
            if word in count:
                count[word] += 1
            else:
                count[word] = 1
        sortedCnt = sorted(count.items(), key=lambda x:(-x[1],x[0]))
        return [item[0] for item in sortedCnt[:k]]
