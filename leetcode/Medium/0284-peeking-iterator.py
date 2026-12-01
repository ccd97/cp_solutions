# 284. Peeking Iterator
# https://leetcode.com/problems/peeking-iterator/
# Difficulty: Medium

# Below is the interface for Iterator, which is already defined for you.
#
# class Iterator:
#     def __init__(self, nums):
#         """
#         Initializes an iterator object to the beginning of a list.
#         :type nums: List[int]
#         """
#
#     def hasNext(self):
#         """
#         Returns true if the iteration has more elements.
#         :rtype: bool
#         """
#
#     def next(self):
#         """
#         Returns the next element in the iteration.
#         :rtype: int
#         """

class PeekingIterator:
    def __init__(self, iterator):
        self.iter = iterator
        self.nextval = self.iter.next() if self.iter.hasNext() else None
        

    def peek(self):
        return self.nextval
        

    def next(self):
        curr = self.nextval
        self.nextval = self.iter.next() if self.iter.hasNext() else None
        return curr
        

    def hasNext(self):
        return self.nextval is not None
        

# Your PeekingIterator object will be instantiated and called as such:
# iter = PeekingIterator(Iterator(nums))
# while iter.hasNext():
#     val = iter.peek()   # Get the next element but not advance the iterator.
#     iter.next()         # Should return the same value as [val].
