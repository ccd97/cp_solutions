// 2341. Count Prefixes of a Given String
// https://leetcode.com/problems/count-prefixes-of-a-given-string/
// Difficulty: Easy

class Solution {
public:

    struct Trie{
        int lc = 0;
        unordered_map<char, Trie*> next;
    };

    void addNode(Trie* t, string s) {
        Trie* ctrie = t;
        for(auto ch : s) {
            auto it = ctrie->next.find(ch);
             if(it == ctrie->next.end()){
                Trie* ntrie = new Trie;
                ctrie->next.emplace(ch, ntrie);
            }
            ctrie = ctrie->next[ch];
        }
        ctrie->lc++;
    }

    int calAns(Trie* t, string s) {
        int ans = 0;
        for(auto ch : s) {
            if(t->next.find(ch) != t->next.end()) {
                t = t->next[ch];
                ans += t->lc;
            }
            else {
                break;
            }
        }
        return ans;
    }


    int countPrefixes(vector<string>& words, string s) {
        Trie* root = new Trie;
        for(auto w : words) {
            addNode(root, w);
        }
        return calAns(root, s);
    }
};
