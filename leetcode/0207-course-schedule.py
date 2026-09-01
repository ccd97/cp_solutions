# 207. Course Schedule
# https://leetcode.com/problems/course-schedule/
# Difficulty: Medium

from collections import defaultdict, deque
class Solution:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        graph = defaultdict(set)
        indegree = [0] * numCourses
        for p in prerequisites:
            graph[p[0]].add(p[1])
            indegree[p[1]] += 1
        q = deque()
        for i in range(numCourses):
            if indegree[i] == 0:
                q.append(i)
        while len(q)  > 0:
            curr = q.popleft()
            for c in graph[curr]:
                indegree[c] -= 1
                if indegree[c] == 0:
                     q.append(c)
        return sum(indegree) == 0
