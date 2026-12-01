# 3291. Minimum Number of Valid Strings to Form Target I
# https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/
# Difficulty: Medium

class Solution:
    def minValidStrings(self, words: List[str], target: str) -> int:
        mod = 1000000007

        class Rhash:
            def __init__(self, s, prime):
                self.phash = []
                self.pow = []

                self.pow.append(1)
                self.phash.append(0)
                
                for ch in s:
                    self.pow.append((self.pow[-1] * prime) % mod)
                    self.phash.append((self.phash[-1] * prime + ord(ch))% mod)

            def hash(self, s, e):
                return (self.phash[e+1] - self.phash[s] * self.pow[e+1-s]) % mod

        
        n = len(target)
        hashes1,hashes2 = set(),set()
        thash1,thash2 = Rhash(target,31), Rhash(target,53)

        for w in words:
            hsh1,hsh2 = 0,0
            for ch in w:
                hsh1 = (hsh1 * 31 + ord(ch)) % mod
                hsh2 = (hsh2 * 53 + ord(ch)) % mod
                hashes1.add(hsh1)
                hashes2.add(hsh2)

        @lru_cache(maxsize=None)
        def solve(idx):
            if idx >= n:
                return 0

            result = n+1

            lo = idx
            hi = n-1
            max_len = 0
            while lo <= hi:
                mid = lo + (hi - lo) // 2
                hsh1 = thash1.hash(idx, mid)
                hsh2 = thash2.hash(idx, mid)
                if hsh1 in hashes1 and hsh2 in hashes2:
                    max_len = mid - idx + 1
                    lo = mid+1
                else:
                    hi = mid-1

            for i in range(max_len):
                result = min(result, 1 + solve(idx+i+1))

            return result

        ans = solve(0)
        return ans if ans != n+1 else -1
