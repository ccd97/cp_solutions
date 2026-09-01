// 718. Maximum Length of Repeated Subarray
// https://leetcode.com/problems/maximum-length-of-repeated-subarray/
// Difficulty: Medium

class Solution {
public:

    struct num_hash{
        unsigned long long prime = 1000000009;

        unsigned long long phash[1004];
        unsigned long long power[1004];

        num_hash(vector<int>& nums){
            long n = nums.size();
            power[0] = 1, phash[0] = 0;
            for(int i=0; i<n; i++){
                power[i+1] = power[i] * prime;
                phash[i+1] = phash[i] * prime + nums[i];
            }
        }

        auto hash(long s, long e){
            return phash[e+1] - phash[s] * power[e-s+1];
        }

    };

    bool isRepeated(int n, auto h1, auto h2, int sz) {
        unordered_set<long long> st;
        for(int i=0; i+sz-1<n; i++) {
            st.insert(h1.hash(i, i+sz-1));
        }
        for(int i=0; i+sz-1<n; i++) {
            if(st.find(h2.hash(i, i+sz-1)) != st.end()) {
                return true;
            }
        }
        return false;
    }

    int findLength(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        auto num1_hash = num_hash(nums1);
        auto num2_hash = num_hash(nums2);
        int s = 0, e = n, mid;
        while(s < e) {
            mid = (s + e + 1) / 2;
            if(isRepeated(n, num1_hash, num2_hash, mid)) {
                s = mid;
            }
            else {
                e = mid - 1;
            }
        }
        return s;
    }
};
