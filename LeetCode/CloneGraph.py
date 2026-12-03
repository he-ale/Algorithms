"""
# Definition for a Node.
"""
class Node:
    def __init__(self, val = 0, neighbors = None):
        self.val = val
        self.neighbors = neighbors if neighbors is not None else []

from collections import deque
from typing import Optional
class Solution:
    def cloneGraph(self, node: Optional['Node']) -> Optional['Node']:
        if not node:
            return None
        
        queue: deque[Node]= deque()
        queue.append(node)

        mapping = {}

        newNode = Node()
        mapping[node] = newNode
        newNode.val = node.val

        while queue:
            oldNode= queue.popleft()
            for n in oldNode.neighbors:
                if n not in mapping:
                    newNode= Node(n.val)
                    queue.append(n)
                    mapping[n]= newNode
                mapping[oldNode].neighbors.append(mapping[n])
        return mapping[node]