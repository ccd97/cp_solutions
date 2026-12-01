# 852. Peak Index in a Mountain Array
# https://leetcode.com/problems/peak-index-in-a-mountain-array/
# Difficulty: Medium

class Solution:
    def peakIndexInMountainArray(self, arr: list[int]) -> int:
            
        lo = 0
        hi = len(arr)-1
        
        while hi - lo >= 2:
            mid = lo + (hi - lo) // 2

            if arr[mid-1] < arr[mid] > arr[mid+1]:
                return mid
            elif arr[mid-1] < arr[mid] < arr[mid+1]:
                lo = mid+1
            else:
                hi = mid-1

        return hi if arr[hi] > arr[lo] else lo
