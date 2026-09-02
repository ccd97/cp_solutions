# 1427. All Elements in Two Binary Search Trees
# https://leetcode.com/problems/all-elements-in-two-binary-search-trees/
# Difficulty: Medium

from collections import deque
class Solution:
    def getAllElements(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> List[int]:

        val1 = deque()
        val2 = deque()

        def dfs(root, result):
            if root:
                dfs(root.left, result)
                result.append(root.val)
                dfs(root.right, result)

        dfs(root1, val1)
        dfs(root2, val2)

        result = []
        while len(val1) > 0 and len(val2) > 0:
            if val1[0] < val2[0]:
                result.append(val1.popleft())
            else:
                result.append(val2.popleft())
        while len(val1) > 0:
            result.append(val1.popleft())
        while len(val2) > 0:
            result.append(val2.popleft())

        return result
