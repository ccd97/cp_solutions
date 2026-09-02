# 424. Longest Repeating Character Replacement
# https://leetcode.com/problems/longest-repeating-character-replacement/
# Difficulty: Medium

class Solution:
    def characterReplacement(self, s: str, k: int) -> int:

        def getval(ln):
            mp = defaultdict(int)
            for i in range(ln):
                mp[s[i]] += 1
            start = 0
            end = ln-1
            while end < len(s):
                mv = 0
                for v in mp.values():
                    if v > mv:
                        mv = v
                if mv + k >= ln:
                    return True
                mp[s[start]] -= 1
                start += 1
                end += 1
                if end < len(s):
                    mp[s[end]] += 1
            return False

        lo = 1
        hi = len(s)

        result = lo

        while lo <= hi:
            mid = lo + (hi-lo) // 2

            if getval(mid):
                result = mid
                lo = mid + 1
            else:
                hi = mid - 1

        return result
