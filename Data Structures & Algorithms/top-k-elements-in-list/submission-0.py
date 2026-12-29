class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        dict={}
        for i in nums:
            dict[i]= 1 + dict.get(i,0)

        final=[]
        sortD = sorted(dict.items(),reverse=True)
        for i in range(k):
            final.append(sortD[i][0])
        return final
