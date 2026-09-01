// 690. Employee Importance
// https://leetcode.com/problems/employee-importance/
// Difficulty: Medium

/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {
    public int getImportance(List<Employee> employees, int id) {
        HashMap<Integer, Employee> graph = new HashMap<>();
        for(var e : employees) {
            graph.put(e.id, e);
        }
        int totalImp = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(id);
        while(!queue.isEmpty()) {
            var curr = graph.get(queue.poll());
            totalImp += curr.importance;
            for(var sub : curr.subordinates) {
                queue.add(sub);
            }
        }
        return totalImp;
    }
}
