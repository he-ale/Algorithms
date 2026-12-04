
class Solution:
    def searchRange(self, nums: list[int], target: int) -> list[int]:

        left = self.binarySearchLeft(nums, target)

        if left == len(nums) or nums[left] != target:
            return [-1, -1]

        right = self.binarySearchRight(nums, target)

        return [left, right]

    def binarySearchLeft(self, nums, target):
        i, j = 0, len(nums)

        while i < j:
            mid = (i + j) // 2

            if nums[mid] < target:
                i = mid + 1
            else:
                j = mid

        return i

    def binarySearchRight(self, nums, target):
        i, j = 0, len(nums)

        while i < j:
            mid = (i + j) // 2

            if nums[mid] <= target:
                i = mid + 1
            else:
                j = mid

        return i - 1
