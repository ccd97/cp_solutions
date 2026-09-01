// 187. Repeated DNA Sequences
// https://leetcode.com/problems/repeated-dna-sequences/
// Difficulty: Medium

class Solution {
public:

    unordered_map<char, long long> dna = {{'A', 2}, {'C', 3}, {'G', 5}, {'T', 7}};
    unordered_map<long long, char> dnai = {{2, 'A'}, {3, 'C'}, {5,'G'}, {7, 'T'}};

    long long power(long long base, long long exponent) {
        long long result = 1;
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result = (result * base);
            }
            exponent = exponent >> 1;
            base = (base * base);
        }
        return result;
    }

    string construct(long long hash) {
        string s = "";
        while(hash > 1) {
            s += dnai[hash%10];
            hash = hash/10;
        }
        return s;
    }

    vector<string> findRepeatedDnaSequences(string s) {
        unordered_map<long long, int> mp;
        vector<string> ans;
        if(s.size() < 10) return ans;
        long long hash = 0;
        for(int i=0; i<10; i++) {
            hash += dna[s[i]] * power(10, i);
        }
        mp[hash] = 1;
        for(int i=10; i<s.size(); i++) {
            hash = floor(hash / 10) + dna[s[i]] * power(10, 9);
            if(mp.find(hash) == mp.end()) mp[hash] = 1;
            else mp[hash]++;
        }
        for(auto me : mp) {
            if(me.second > 1) {
                ans.push_back(construct(me.first));
            }
        }
        return ans;
    }
};
