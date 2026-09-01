// 3202. High-Access Employees
// https://leetcode.com/problems/high-access-employees/
// Difficulty: Medium

class Solution {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        List<String> ans = new ArrayList<>();
        HashMap<String, List<Integer>> mp = new HashMap<>();
        for(var at : access_times) {
            var emp = at.get(0);
            var tm = at.get(1);
            int ctm = (tm.charAt(0)-'0') * 600 + (tm.charAt(1)-'0') * 60 + (tm.charAt(2)-'0') * 10 + (tm.charAt(3)-'0');
            if(mp.containsKey(emp)) mp.get(emp).add(ctm);
            else {
                ArrayList<Integer> lst = new ArrayList<>();
                lst.add(ctm);
                mp.put(emp, lst);
            }
        }
        for(var emp : mp.keySet()) {
            var empat = mp.get(emp);
            Collections.sort(empat);
            for(int i=2; i<empat.size(); i++) {
                if(empat.get(i) - empat.get(i-2) < 60) {
                    ans.add(emp);
                    break;
                }
            }
        }
        return ans;
    }
}
