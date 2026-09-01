// 438. Find All Anagrams in a String
// https://leetcode.com/problems/find-all-anagrams-in-a-string/
// Difficulty: Medium

class Solution {

    long mod = 1000000007;

    long multiply(long a, long b) {
        return (a * b)% mod;
    }

    long div(long a, long b) {
        long mulf;
        while(b != 1) {
            mulf = mod/b + 1;
            a = (a * mulf) % mod;
            b = (b * mulf) % mod;
        }
        return a;
    }

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        long[] multA = new long[s.length()+1];
        long[] sumA = new long[s.length()+1];
        sumA[0] = 0;
        multA[0] = 1;
        for(int i=0; i<s.length(); i++) {
            multA[i+1] = multiply(multA[i], s.charAt(i)-'a'+2);
            sumA[i+1] = sumA[i] + (s.charAt(i)-'a'+2);
        }
        long pmul = 1, psum = 0;
        for(int i=0; i<p.length(); i++) {
            pmul = multiply(pmul, p.charAt(i)-'a'+2);
            psum += p.charAt(i)-'a'+2;
        }
        for(int i=0; i<s.length()-p.length()+1; i++) {
            long currM = div(multA[i+p.length()], multA[i]);
            long currS = sumA[i+p.length()] - sumA[i];
            if(currM == pmul && currS == psum) ans.add(i);
        }
        return ans;
    }
}
