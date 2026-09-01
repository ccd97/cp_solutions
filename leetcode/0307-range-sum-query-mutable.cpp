// 307. Range Sum Query - Mutable
// https://leetcode.com/problems/range-sum-query-mutable/
// Difficulty: Medium

class NumArray {
public:
    vector<int> BIT;
    int sz;

    NumArray(vector<int>& nums) {
        sz = nums.size();
        BIT.resize(sz+1, 0);
        for(int i=0; i<sz; i++) {
            update(i, nums[i]);
        }
    }

    void update(int index, int val) {
        int incVal = val - sumRange(index, index);
        index++;
        while(index <= sz) {
            BIT[index] += incVal;
            index += (index & (-index));
        }
    }

    int sum(int index) {
        int sm = 0;
        index++;
        while(index > 0) {
            sm += BIT[index];
            index -= (index & (-index));
        }
        return sm;
    }

    int sumRange(int left, int right) {
        return sum(right) - sum(left-1);
    }
};

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray* obj = new NumArray(nums);
 * obj->update(index,val);
 * int param_2 = obj->sumRange(left,right);
 */
