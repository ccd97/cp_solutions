// 782. Jewels and Stones
// https://leetcode.com/problems/jewels-and-stones/
// Difficulty: Easy

class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int ans = 0;
        HashSet<Character> st = new HashSet<>();
        for(int i=0; i<jewels.length(); i++) st.add(jewels.charAt(i));
        for(int i=0; i<stones.length(); i++) ans += st.contains(stones.charAt(i))?1:0;
        return ans;
    }
}
