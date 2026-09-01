// 17. Letter Combinations of a Phone Number
// https://leetcode.com/problems/letter-combinations-of-a-phone-number/
// Difficulty: Medium

class Solution {
    List<String> ans = new ArrayList<>();
    HashMap<Character, List<Character>> mp = new HashMap<>();

    Solution() {
        mp.put('2', List.of('a','b','c'));
        mp.put('3', List.of('d','e','f'));
        mp.put('4', List.of('g','h','i'));
        mp.put('5', List.of('j','k','l'));
        mp.put('6', List.of('m','n','o'));
        mp.put('7', List.of('p','q','r', 's'));
        mp.put('8', List.of('t','u','v'));
        mp.put('9', List.of('w','x','y', 'z'));
    }

    private void solve(String digits, int p1, String sans) {
        if(p1 >= digits.length()){
            ans.add(sans);
            return;
        }
        for(var alp : mp.get(digits.charAt(p1))) {
            solve(digits, p1+1, sans + alp);
        }
    }

    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0)
            return List.of();
        solve(digits, 0, "");
        return ans;
    }
}
