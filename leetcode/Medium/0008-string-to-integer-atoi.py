# 8. String to Integer (atoi)
# https://leetcode.com/problems/string-to-integer-atoi/
# Difficulty: Medium

class Solution:
    def myAtoi(self, s: str) -> int:
        result = 0
        isneg = False
        signcheck = False
        start = False
        done = False
        for c in s:
            if c == ' ' and not start:
                continue
            elif c == '+' and not signcheck:
                start = True
                signcheck = True
            elif c == '-' and not signcheck:
                start = True
                signcheck = True
                isneg = True
            elif c >= '0' and c <= '9':
                signcheck = True
                start = True
                if c == '0' and start == False:
                    continue
                result *= 10
                result += ord(c) - ord('0')
            else:
                done = True
            
            if isneg and result > 2**31:
                result = 2**31
                break
            if not isneg and result > 2**31 - 1:
                result = 2**31 - 1
                break
            
            if done:
                break

        return result if not isneg else -1*result
