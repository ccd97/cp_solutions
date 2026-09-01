# 222. Count Complete Tree Nodes
# https://leetcode.com/problems/count-complete-tree-nodes/
# Difficulty: Medium

class Solution:
    def countNodes(self, root: Optional[TreeNode]) -> int:
        h = 0
        curr = root
        while curr != None:
            curr = curr.left
            h += 1

        if h == 0:
            return 0

        def exists(nnn):
            nn = nnn
            curr = root
            for i in range(h-2, -1, -1):
                if not curr:
                    return False
                if nn // (2**i) == 0:
                    curr = curr.left
                else:
                    curr = curr.right
                nn = nn % (2**i)

            return curr is not None

        lo = 0
        hi = 2**(h-1)-1

        nodes = 0

        while lo <= hi:
            mid = lo + (hi - lo) // 2

            if exists(mid):
                nodes = mid
                lo = mid + 1
            else:
                hi = mid - 1

        return 2**(h-1) + nodes
