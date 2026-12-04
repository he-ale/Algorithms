class Solution:
    def searchMatrix(self, matrix: list[list[int]], target: int) -> bool:
        i= 0
        j= len(matrix)-1
        while (i <= j):
            mid= (i + j)//2
            if (matrix[mid][0] <= target and matrix[mid][-1] >= target):
                i= mid
                break
            elif(matrix[mid][0] > target):
                j= mid-1
            else:
                i= mid+1
        if i>=len(matrix) or j<0:
            return False
        return self.binarySearch(matrix[i], target)      

    def binarySearch(self, nums: list[int], target: int):
        i= 0
        j= len(nums)-1
        while (i <= j):
            mid= (i + j)//2
            if (nums[mid]==target):
                return True
            elif(nums[mid] > target):
                j= mid-1
            else:
                i= mid+1
        return False