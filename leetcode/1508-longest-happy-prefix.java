// 1508. Longest Happy Prefix
// https://leetcode.com/problems/longest-happy-prefix/
// Difficulty: Hard

class Solution {

    class SHash {
        int[] powers;
        int[] phash;
        int prime = 1000000007;

        SHash(String s) {
            powers = new int[s.length()+1];
            phash = new int[s.length()+1];
            powers[0] = 1;
            phash[0] = 0;

            for(int i=0; i<s.length(); i++) {
                powers[i+1] = powers[i] * prime;
                phash[i+1] = phash[i] * prime + s.charAt(i);
            }
        }

        int hash(int s, int e){
            return phash[e+1] - phash[s] * powers[e-s+1];
        }
    }

    public String longestPrefix(String s) {
        int n = s.length()-1;
        var shash = new SHash(s);
        for(int i=n; i>0; i--) {
            if(shash.hash(0, i-1) == shash.hash(n-i+1, n)) {
                return s.substring(0, i-1+1);
            }
        }
        return "";
    }
}
