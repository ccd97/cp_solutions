// 3905. Partition String
// https://leetcode.com/problems/partition-string/
// Difficulty: Medium

class Solution {
    public List<String> partitionString(String s) {
        List<String> result = new ArrayList<String>();
        HashSet<String> st = new HashSet<String>();
        String crr = "";
        for(int i=0; i<s.length(); i++) {
            crr += s.charAt(i);
            if(!st.contains(crr)) {
                st.add(crr);
                result.add(crr);
                crr = "";
            }
        }
        return result;
    }
}
