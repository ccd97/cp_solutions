# 1207. Delete Nodes And Return Forest
# https://leetcode.com/problems/delete-nodes-and-return-forest/
# Difficulty: Medium

from collections import deque

class Solution:

    def delNodes(self, root: Optional[TreeNode], to_delete: List[int]) -> List[TreeNode]:
        to_delete = set(to_delete)
        result = set()
        result.add(root)

        queue = deque()
        queue.append([root, None])
        while len(queue) > 0:
            top = queue.popleft()
            if top[0].left:
                queue.append([top[0].left, top[0]])
            if top[0].right:
                queue.append([top[0].right, top[0]])
            if top[0].val in to_delete:
                if top[0] in result:
                    result.remove(top[0])
                if top[0].left:
                    result.add(top[0].left)
                if top[0].right:
                    result.add(top[0].right)
                if top[1] and top[1].left == top[0]:
                    top[1].left = None
                if top[1] and top[1].right == top[0]:
                    top[1].right = None


        return list(result)
