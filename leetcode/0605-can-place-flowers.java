// 605. Can Place Flowers
// https://leetcode.com/problems/can-place-flowers/
// Difficulty: Easy

class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int zc = 0, mx = 0, i=0;
        for(i=0; i<flowerbed.length; i++) {
            if(flowerbed[i] == 1) break;
            zc++;
        }
        if(i == flowerbed.length) {
            mx += (zc+1)/2;
        }
        else {
            mx += zc/2;
        }
        zc = 0;
        for(; i<flowerbed.length; i++) {
            if(flowerbed[i] == 0) {
                zc++;
            }
            else {
                mx += (zc-1)/2;
                zc = 0;
            }
        }
        mx += zc/2;
        return n <= mx;
    }
}
