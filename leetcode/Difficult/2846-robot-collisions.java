// 2846. Robot Collisions
// https://leetcode.com/problems/robot-collisions/
// Difficulty: Hard

class Solution {

    class Robot {
        int idx;
        int pos;
        int heal;
        boolean left;

        Robot(int i, int p, int h, boolean l) {
            idx = i; pos = p; heal = h; left = l;
        }
    }

    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Robot[] robots = new Robot[n];
        for(int i=0; i<n; i++) {
            robots[i] = new Robot(i, positions[i], healths[i], directions.charAt(i) == 'L');
        }
        Arrays.sort(robots, (Robot a, Robot b) -> a.pos - b.pos);
        Stack<Robot> stack = new Stack<>();
        for(int i=0; i<n; i++) {
            if(stack.isEmpty() || stack.peek().left == robots[i].left) {
                stack.push(robots[i]);
            }
            else {
                int h = robots[i].heal;
                while(!stack.isEmpty() && !stack.peek().left && robots[i].left && h > 0) {
                    if(stack.peek().heal < h) {
                        h -= 1;
                        stack.pop();
                    }
                    else if(stack.peek().heal > h) {
                        stack.peek().heal -= 1;
                        h = 0;
                    }
                    else {
                        stack.pop();
                        h = 0;
                    }
                }
                if(h > 0) {
                    robots[i].heal = h;
                    stack.push(robots[i]);
                }
            }
        }
        Robot[] survivors = stack.toArray(new Robot[0]);
        Arrays.sort(survivors, (a, b) -> a.idx - b.idx);

        List<Integer> ans = new ArrayList<>();
        for(Robot robot : survivors) {
            ans.add(robot.heal);
        }
        return ans;
    }
}
