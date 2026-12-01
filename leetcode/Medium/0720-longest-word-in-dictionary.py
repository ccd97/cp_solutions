# 720. Longest Word in Dictionary
# https://leetcode.com/problems/longest-word-in-dictionary/
# Difficulty: Medium

class Solution:
    def longestWord(self, words: list[str]) -> str:

        class TrieNode:
            def __init__(self):
                self.leaf = False
                self.next = {}

        def add(root, word):
            curr = root
            for ch in word:
                if ch not in curr.next:
                    curr.next[ch] = TrieNode()
                curr = curr.next[ch]
            curr.leaf = True

    
        def findLargest(root):
            currMaxStr = ""
            queue = deque([])
            queue.append([root, ""])
            while len(queue) > 0:
                currNode, currStr = queue.popleft()
                if (len(currStr) > len(currMaxStr)) or (len(currStr) == len(currMaxStr) and currStr < currMaxStr):
                    currMaxStr = currStr 
                for ch in currNode.next:
                    if currNode.next[ch].leaf:
                        queue.append([currNode.next[ch], currStr + ch])

            return currMaxStr


        trieRoot = TrieNode()
        for w in words:
            add(trieRoot, w)

        return findLargest(trieRoot)
