// 1119. Robot Bounded In Circle
// https://leetcode.com/problems/robot-bounded-in-circle/
// Difficulty: Medium

class Solution {
public:
    bool isRobotBounded(string ins) {
        int x = 0, y = 0, pos = 0;
        do{
            iterOnce(x, y, pos, ins);
        } while(pos != 0);
        if(x == 0 && y == 0) return true;
        else return false;
    }

    void iterOnce(int &x, int &y, int &pos, string &ins) {
        for(int i=0; i<ins.size(); i++) {
            if(ins[i] == 'G') {
                if(pos == 0) x++;
                if(pos == 1) y++;
                if(pos == 2) x--;
                if(pos == 3) y--;
            }
            if(ins[i] == 'L') pos = (pos + 1) % 4;
            if(ins[i] == 'R') pos = (pos + 3) % 4;
        }
    }
};
