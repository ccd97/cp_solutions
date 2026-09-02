# 744. Network Delay Time
# https://leetcode.com/problems/network-delay-time/
# Difficulty: Medium

from collections import defaultdict
import heapq

class Solution:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        graph = defaultdict(lambda : defaultdict(int))
        dist = [float('inf')]*n
        for t in times:
            graph[t[0]-1][t[1]-1] = t[2]


        dist[k-1] = 0
        queue = [(0, k-1)]

        while len(queue) > 0:
            d,curr = heapq.heappop(queue)

            if d > dist[curr]:
                continue

            for next in graph[curr]:
                new_d = d + graph[curr][next]
                if new_d < dist[next]:
                    dist[next] = new_d
                    heapq.heappush(queue, (dist[next],next))

        result = max(dist)
        return -1 if result == float('inf') else result
