// 1334. Sum of Numbers With Units Digit K
// https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/
// Difficulty: Medium

class Solution {
    public int minimumNumbers(int num, int k) {
        if(num == 0) return 0;
        for(int i=1; i<=10; i++) {
            if((k*i)%10 == num%10) {
                if(k*i <= num) return i;
                else return -1;
            }
        }
        return -1;
    }
}
