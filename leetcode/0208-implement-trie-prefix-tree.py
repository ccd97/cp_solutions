# 208. Implement Trie (Prefix Tree)
# https://leetcode.com/problems/implement-trie-prefix-tree/
# Difficulty: Medium

from collections import defaultdict

class Trie:


    class TrieNode:

        def __init__(self, leaf=False):
            self.next = {}
            self.leaf = leaf

    def __init__(self):
        self.root = self.TrieNode()


    def insert(self, word: str) -> None:
        curr = self.root
        for c in word:
            if c not in curr.next:
                node = self.TrieNode()
                curr.next[c] = node
            curr = curr.next[c]
        curr.leaf = True

    def search(self, word: str, strict: bool=True) -> bool:
        curr = self.root
        for c in word:
            if c not in curr.next:
                return False
            curr = curr.next[c]
        return curr.leaf if strict else True


    def startsWith(self, prefix: str) -> bool:
        return self.search(prefix, False)



# Your Trie object will be instantiated and called as such:
# obj = Trie()
# obj.insert(word)
# param_2 = obj.search(word)
# param_3 = obj.startsWith(prefix)
