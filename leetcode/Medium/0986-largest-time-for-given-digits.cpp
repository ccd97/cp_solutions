// 986. Largest Time for Given Digits
// https://leetcode.com/problems/largest-time-for-given-digits/
// Difficulty: Medium

class Solution {
public:
    string largestTimeFromDigits(vector<int>& arr) {
        sort(arr.begin(), arr.end());
        int a,b,c,d;
        int max = -1;
        do {
            if(arr[0] > 2) continue;
            if(arr[0] == 2 and arr[1] > 3) continue;
            if(arr[2] > 5) continue;
            //cout<<arr[0]<<arr[1]<<":"<<arr[2]<<arr[3]<<endl;
            int min = (arr[0]*10+arr[1])*60 + arr[2]*10+arr[3];
            if(min > max) {
                max = min;
                a = arr[0], b = arr[1], c = arr[2], d = arr[3];
            }
        } while(next_permutation(arr.begin(), arr.end()));
        if(max == -1) return "";
        return to_string(a) + to_string(b) + ":" + to_string(c) + to_string(d);

    }
};
