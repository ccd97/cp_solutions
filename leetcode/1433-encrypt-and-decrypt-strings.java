// 1433. Encrypt and Decrypt Strings
// https://leetcode.com/problems/encrypt-and-decrypt-strings/
// Difficulty: Hard

class Encrypter {

    HashMap<Character, String> map = new HashMap<>();

    class Trie {
        int count;
        HashMap<String, Trie> nxt;

        Trie() {
            nxt = new HashMap<>();
            count = 0;
        }
    }

    void trieAdd(Trie root, String word, HashMap<Character, String> map) {
        Trie curr = root;
        for(var c : word.toCharArray()) {
            var decryptWord = map.get(c);
            if(!curr.nxt.containsKey(decryptWord)) {
                Trie newNode = new Trie();
                curr.nxt.put(decryptWord, newNode);
            }
            curr = curr.nxt.get(decryptWord);
        }
        curr.count++;
    }

    int getCount(Trie root, String word, HashMap<Character, String> map) {
        Trie curr = root;
        for(int i=0; i<word.length(); i+=2) {
            String currStr = "" + word.charAt(i) + word.charAt(i+1);
            if(!curr.nxt.containsKey(currStr)) return 0;
            curr = curr.nxt.get(currStr);
        }
        return curr.count;
    }

    Trie root = new Trie();

    public Encrypter(char[] keys, String[] values, String[] dictionary) {
        int size = keys.length;
        for(int i=0; i<size; i++) {
            map.put(keys[i], values[i]);
        }
        for(var d : dictionary) {
            trieAdd(root, d, map);
        }
    }

    public String encrypt(String word1) {
        String result = "";
        for(var c : word1.toCharArray()) {
            if(!map.containsKey(c)) return "";
            result += map.get(c);
        }
        return result;
    }

    public int decrypt(String word2) {
        return getCount(root, word2, map);
    }
}

/**
 * Your Encrypter object will be instantiated and called as such:
 * Encrypter obj = new Encrypter(keys, values, dictionary);
 * String param_1 = obj.encrypt(word1);
 * int param_2 = obj.decrypt(word2);
 */
