// 2137. Final Value of Variable After Performing Operations
// https://leetcode.com/problems/final-value-of-variable-after-performing-operations/
// Difficulty: Easy

class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int ans = 0;
        for(var o : operations) {
            if(o.charAt(0) == '+' || o.charAt(2) == '+') ans++;
            else ans--;
        }
        return ans;
    }
}
