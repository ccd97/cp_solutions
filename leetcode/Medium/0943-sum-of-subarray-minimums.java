// 943. Sum of Subarray Minimums
// https://leetcode.com/problems/sum-of-subarray-minimums/
// Difficulty: Medium

class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] nsl = new int[n];
        int[] nsr = new int[n];
        Arrays.fill(nsl, -1);
        Arrays.fill(nsr, -1);
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++) {
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) {
                nsl[st.pop()] = i;
            }
            st.push(i);
        }
        st.clear();
        for(int i=n-1; i>=0; i--) {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                nsr[st.pop()] = i;
            }
            st.push(i);
        }

        long ans = 0;
        for(int i=0; i<n; i++) {
            long l = ((nsl[i]!=-1)?(nsl[i]-i-1):(n-1-i)) + 1;
            long r = ((nsr[i]!=-1)?(i-1-nsr[i]):(i)) + 1;
            ans = (ans + modMul(arr[i],modMul(l,r))) % 1000000007;
        }
        return (int)ans;
    }

    long modMul(long a, long b) {
        return (a*b) % 1000000007;
    }
}
