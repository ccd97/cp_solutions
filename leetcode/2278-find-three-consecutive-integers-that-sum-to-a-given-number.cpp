// 2278. Find Three Consecutive Integers That Sum to a Given Number
// https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/
// Difficulty: Medium

class Solution {
public:
    vector<long long> sumOfThree(long long num) {
        vector<long long> ans;
        if(num%3 != 0) return ans;
        long long ast = num/3 - 1;
        ans.push_back(ast);
        ans.push_back(ast + 1);
        ans.push_back(ast + 2);
        return ans;
    }
};
