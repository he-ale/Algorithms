import math
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right
class Solution:
    def isValidBST(self, root: TreeNode | None) -> bool:
        return self.validate(root, -math.inf, math.inf)

    def validate(self, node: TreeNode|None, minVal: int, maxVal: int):
        if (not node):
            return True
        if (minVal < node.val < maxVal):
            return self.validate(node.left, minVal, node.val) and self.validate(node.right, node.val,maxVal)
        return False