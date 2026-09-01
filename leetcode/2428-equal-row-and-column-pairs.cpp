// 2428. Equal Row and Column Pairs
// https://leetcode.com/problems/equal-row-and-column-pairs/
// Difficulty: Medium

class Solution {
public:
    struct Trie {
        int leaf = 0;
        unordered_map<int, Trie*> next;
    };

    void add(Trie* root, vector<int> num) {
        Trie* t = root;
        for(auto n : num) {
            if(t->next.find(n) == t->next.end()) {
                Trie* nt = new Trie;
                t->next[n] = nt;
            }
            t = t->next[n];
        }
        t->leaf++;
    }

    int solveSub(Trie* root, vector<int> num) {
        Trie* t = root;
        for(auto n : num) {
            if(t->next.find(n) == t->next.end()) {
                return 0;
            }
            t = t->next[n];
        }
        if(t->leaf > 0) {
            return t->leaf;
        }
        return 0;
    }

    int equalPairs(vector<vector<int>>& grid) {
        Trie* trie = new Trie;
        int ans = 0;
        for(int i=0; i<grid.size(); i++) {
            add(trie, grid[i]);
        }
        for(int i=0; i<grid.size(); i++) {
            vector<int> num;
            for(int j=0; j<grid[0].size(); j++) {
                num.push_back(grid[j][i]);
            }
            ans += solveSub(trie, num);
        }
        return ans;
    }
};
