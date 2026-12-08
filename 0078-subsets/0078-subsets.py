class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        result=[]
        def generate(curr,ind):
            if ind==len(nums):
                result.append(curr.copy())
                return
            curr.append(nums[ind])
            generate(curr,ind+1)
            curr.pop()
            generate(curr,ind+1)
        generate([],0)
        return result
        