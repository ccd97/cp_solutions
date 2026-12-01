# 474. Ones and Zeroes
# https://leetcode.com/problems/ones-and-zeroes/
# Difficulty: Medium

class Solution:
    def findMaxForm(self, strs: List[str], m: int, n: int) -> int:
        counts = []
        for s in strs:
            zeros = 0
            for ch in s:
                if ch == '0':
                    zeros += 1
            counts.append([zeros, len(s)-zeros])
        
        @lru_cache(maxsize=None)
        def solve(idx, m, n):
            if idx >= len(counts):
                return 0
            
            op1,op2 = 0,0

            # op 1 - take
            if m - counts[idx][0] >= 0 and n - counts[idx][1] >= 0:
                op1 = 1 + solve(idx+1, m - counts[idx][0], n - counts[idx][1])

            # op 2 - not take
            op2 = solve(idx+1, m, n)

            return max(op1, op2)


        return solve(0, m ,n)
