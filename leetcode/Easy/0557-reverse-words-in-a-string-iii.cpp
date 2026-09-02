// 557. Reverse Words in a String III
// https://leetcode.com/problems/reverse-words-in-a-string-iii/
// Difficulty: Easy

class Solution {
public:
    string reverseWords(string s) {
        string res = "";
        stack<char> stk;
        for(char ch : s) {
            if(ch == ' ') {
                while(!stk.empty()){
                    res += stk.top();
                    stk.pop();
                }
                res += ch;
            }
            else stk.push(ch);
        }
        while(!stk.empty()){
            res += stk.top();
            stk.pop();
        }
        return res;
    }
};
