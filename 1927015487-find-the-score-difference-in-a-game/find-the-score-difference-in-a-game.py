class Solution:
    def scoreDifference(self, nums: List[int]) -> int:
        active = 0  # 0 = player 1, 1 = player 2
        scores = [0, 0]
        for i, num in enumerate(nums):
            if num % 2 == 1:
                active = 1 - active
            if i % 6 == 5:
                active = 1 - active
            scores[active] += num
        return scores[0] - scores[1]

