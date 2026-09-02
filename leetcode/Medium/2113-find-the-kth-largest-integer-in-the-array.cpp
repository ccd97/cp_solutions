// 2113. Find the Kth Largest Integer in the Array
// https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/
// Difficulty: Medium

class Solution {
public:

    string kthLargestNumber(vector<string>& nums, int k) {
        auto cmp = [](string num1, string num2) {
            if(num1.length() == num2.length()) {
                for(int i=0; i<num1.size(); i++) {
                    if(num1[i] > num2[i]) return true;;
                    if(num1[i] < num2[i]) return false;
                }
            }
            return num1.length() > num2.length();
        };
        multiset<string, decltype(cmp)> st;
        int idx = 1;
        for(auto n : nums) {
            st.insert(n);
        }
        for(auto se : st) {
            if(idx == k) {
                return se;
            }
            idx++;
        }
        return "";
    }
};
