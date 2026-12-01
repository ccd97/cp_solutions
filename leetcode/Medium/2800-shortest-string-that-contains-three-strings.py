# 2800. Shortest String That Contains Three Strings
# https://leetcode.com/problems/shortest-string-that-contains-three-strings/
# Difficulty: Medium

class Solution:
    def minimumString(self, a: str, b: str, c: str) -> str:
        
        def combineall(a,b,c):
            return combine(combine(a,b), c)

        def isfulloverlap(a,b):
            if len(a) > len(b):
                a,b = b,a
            
            for i in range(len(b)-len(a)+1):
                if b[i:i+len(a)] == a:
                    return True
            
            return False

        def combine(a,b):
            if isfulloverlap(a,b):
                return a if len(a) > len(b) else b

            overlap = 0
            for i in range(1, len(min(a,b))+1):
                if a[len(a)-i:] == b[:i]:
                    overlap = i
            return a + b[overlap:]

        combs = [(a,b,c), (a,c,b), (b,a,c), (b,c,a), (c,a,b), (c,b,a)]

        answer = a + b + c
        for comb in combs:
            result = combineall(*comb)
            if len(result) < len(answer):
                answer = result
            if len(result) == len(answer) and result < answer:
                answer = result

        return answer
