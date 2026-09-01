// 648. Replace Words
// https://leetcode.com/problems/replace-words/
// Difficulty: Medium

class Solution {

    class Trie {
        Trie[] next = new Trie[26];
        int wordIdx = -1;
    }

    void trieAdd(Trie root, String word, int wordIdx) {
        var curr = root;
        for(var c : word.toCharArray()) {
            if(curr.next[c-'a'] == null) {
                curr.next[c-'a'] = new Trie();
            }
            curr = curr.next[c-'a'];
        }
        curr.wordIdx = wordIdx;
    }

    int trieFind(Trie root, String word) {
        var curr = root;
        for(var c: word.toCharArray()) {
            curr = curr.next[c-'a'];
            if(curr == null) return -1;
            if(curr.wordIdx != -1) return curr.wordIdx;
        }
        return -1;
    }

    public String replaceWords(List<String> dictionary, String sentence) {
        Trie root = new Trie();
        for(int i=0; i<dictionary.size(); i++) {
            trieAdd(root, dictionary.get(i), i);
        }
        String[] splittedSent = sentence.split(" ");
        for(int i=0; i<splittedSent.length; i++) {
            var idx = trieFind(root, splittedSent[i]);
            if(idx != -1) {
                splittedSent[i] = dictionary.get(idx);
            }
        }
        return String.join(" ", splittedSent);
    }
}
