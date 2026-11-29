class Solution:
    def findMin(self, nums: list[int]) -> int:
        if (len(nums) == 1):
            return nums[0]
        if (nums[0] < nums[-1]):
            return nums[0]
        i= 0
        j= len(nums)-1
        while (i > j):
            mid= (i + j)//2
            if (nums[i] > nums[mid] and nums[mid] < nums[j]):
                j= mid
            else:
                i= mid
        return nums[i]
