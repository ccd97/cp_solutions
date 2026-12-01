# 957. Prison Cells After N Days
# https://leetcode.com/problems/prison-cells-after-n-days/
# Difficulty: Medium

class Solution:
    def prisonAfterNDays(self, cells: list[int], n: int) -> list[int]:

        def toNum(cell):
            num = 0
            for i in range(8):
                num += cell[i] << 8-i-1
            return num
        
        def toCell(num):
            result = [0] * 8
            for i in range(8):
                if num & 1:
                    result[8-i-1] = 1
                num >>= 1
            return result

        distinct = {}
        nums = []
        for i in range(257):
            curr = toNum(cells)
            if n == i:
                break
            if curr in distinct:
                loopSize = i - distinct[curr]
                advance = (n - i) % loopSize
                cells = toCell(nums[distinct[curr] + advance])
                break
            else:
                distinct[curr] = i
                nums.append(curr)

            copyCells = list(cells)
            for j in range(8):
                if j == 0 or j == 7:
                    copyCells[j] = 0
                elif cells[j-1] == cells[j+1]:
                    copyCells[j] = 1
                else:
                    copyCells[j] = 0
            cells = copyCells

        return cells
