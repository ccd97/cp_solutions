// 871. Keys and Rooms
// https://leetcode.com/problems/keys-and-rooms/
// Difficulty: Medium

class Solution {

    HashSet<Integer> visited = new HashSet<>();

    void dfs(List<List<Integer>> rooms, int curr) {
        visited.add(curr);
        for(var r : rooms.get(curr)) {
            if(!visited.contains(r)) dfs(rooms, r);
        }
    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        dfs(rooms, 0);
        return visited.size() == n;
    }
}
