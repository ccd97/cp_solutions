// 207. Course Schedule
// https://leetcode.com/problems/course-schedule/
// Difficulty: Medium

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        HashMap<Integer, List<Integer>> gph = new HashMap<>();
        for(var path : prerequisites) {
            indegree[path[0]]++;
            if(gph.containsKey(path[1])) gph.get(path[1]).add(path[0]);
            else gph.put(path[1], new ArrayList<Integer>(Arrays.asList(path[0])));
        }
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0; i<numCourses; i++) {
            if(indegree[i] == 0) {
                queue.add(i);
                indegree[i] = -1;
            }
        }
        while(!queue.isEmpty()) {
            var ele = queue.remove();
            if(!gph.containsKey(ele)) continue;
            for(var n : gph.get(ele)) {
                indegree[n]--;
            }
            for(int i=0; i<numCourses; i++) {
                if(indegree[i] == 0) {
                    queue.add(i);
                    indegree[i] = -1;
                }
            }
        }
        for(int i=0; i<numCourses; i++) {
            if(indegree[i] != -1) {
                return false;
            }
        }
        return true;
    }
}
