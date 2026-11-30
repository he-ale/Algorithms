import heapq

class Solution:
    def lastStoneWeight(self, stones: list[int]) -> int:
        stones= [-stone for stone in stones]
        heapq.heapify(stones)
        while (len(stones) > 1):
            a= -heapq.heappop(stones)
            b= -heapq.heappop(stones)
            if (a != b):
                heapq.heappush(stones, a-b)

        return -stones[0] if len(stones)==1 else 0    