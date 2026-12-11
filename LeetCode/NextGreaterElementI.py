class Solution:
    def nextGreaterElement(self, nums1: list[int], nums2: list[int]) -> list[int]:
        stack= [nums2[0]]
        register= {}
        for e in nums2[1:]:
            while stack and stack[-1]<e:
                register[stack[-1]]= e
                stack.pop()
            stack.append(e)
        for i in range(len(nums1)):
            if nums1[i] not in register:
                nums1[i]= -1
            else:
                nums1[i]= register[nums1[i]]

        return nums1