# Definition for singly-linked list.
import heapq
import itertools

class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next
class Solution:
    def mergeKLists(self, lists: list[ListNode | None]) -> ListNode | None:
        heap= []
        counter= itertools.count()
        for node in lists:
            heapq.heappush(heap, (node.val, next(counter), node))

        dummy= ListNode()
        current= dummy
        while (heap):
            _, _, node= heapq.heappop()
            current.next= node
            current= current.next
            if node.next:
                heapq.heappush(heap, (node.next.val, next(counter), node.next))
        return dummy.next