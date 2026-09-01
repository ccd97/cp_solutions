// 211. Design Add and Search Words Data Structure
// https://leetcode.com/problems/design-add-and-search-words-data-structure/
// Difficulty: Medium

class WordDictionary {

    class Trie {
        boolean isLeaf = false;
        Trie[] next = new Trie[26];
    }

    Trie root;

    public WordDictionary() {
        root = new Trie();
    }

    public void addWord(String word) {
        Trie curr = root;
        for(int i=0; i<word.length(); i++) {
            int cc = word.charAt(i) - 'a';
            if(curr.next[cc] == null) {
                var nt = new Trie();
                curr.next[cc] = nt;
            }
            curr = curr.next[cc];
        }
        curr.isLeaf = true;
    }

    public boolean dfs(String word, int idx, Trie curr) {
        if(idx == word.length()){
            return curr.isLeaf;
        }
        if(word.charAt(idx) == '.') {
            boolean sucess = false;
            for(int i=0; i<26; i++) {
                if(curr.next[i] != null) sucess = sucess || dfs(word, idx+1, curr.next[i]);
                if(sucess) return true;
            }
            return false;
        }
        else {
            int cc = word.charAt(idx) - 'a';
            if(curr.next[cc] == null) {
                return false;
            }
            else return dfs(word, idx+1, curr.next[cc]);
        }
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */
