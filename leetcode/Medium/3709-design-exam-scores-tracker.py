# 3709. Design Exam Scores Tracker
# https://leetcode.com/problems/design-exam-scores-tracker/
# Difficulty: Medium

import bisect

class ExamTracker:

    def __init__(self):
        self.sm = 0
        self.data = []
        self.data.append((0,0))
        

    def record(self, time: int, score: int) -> None:
        self.sm += score
        self.data.append((time, self.sm))
        

    def totalScore(self, startTime: int, endTime: int) -> int:
        idx1 = bisect.bisect_left(self.data, startTime, key=lambda x: x[0]) - 1
        idx2 = bisect.bisect_right(self.data, endTime, key=lambda x: x[0]) - 1
        return self.data[idx2][1] - self.data[idx1][1]
        


# Your ExamTracker object will be instantiated and called as such:
# obj = ExamTracker()
# obj.record(time,score)
# param_2 = obj.totalScore(startTime,endTime)
