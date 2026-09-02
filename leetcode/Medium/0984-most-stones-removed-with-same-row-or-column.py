# 984. Most Stones Removed with Same Row or Column
# https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/
# Difficulty: Medium

from collections import defaultdict
class Solution:
    def removeStones(self, stones: List[List[int]]) -> int:
        result = 0
        visited = set()
        graph = defaultdict(set)
        for x,y in stones:
            graph[x].add(100000 + y)
            graph[100000 + y].add(x)

        def dfs(x,y):
            visited.add((x,y))
            for c in graph[x]:
                if (x,c - 100000) not in visited:
                    dfs(x,c - 100000)
            for c in graph[y + 100000]:
                if (c,y) not in visited:
                    dfs(c,y)


        for x,y in stones:
            if (x,y) not in visited:
                result += 1
                dfs(x,y)

        return len(stones) - result
