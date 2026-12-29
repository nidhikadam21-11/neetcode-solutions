class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        dic={}
        for i in range(len(nums)):
            if nums[i]-1 not in dic:
                dic.append[i]
            else:
                dic[nums[i]-1]=i
        return max(len(value) for value in dic.values()) + 1