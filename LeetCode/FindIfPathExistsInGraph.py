from collections import deque

class Solution:
    def validPath(self, n: int, edges: list[list[int]], source: int, destination: int) -> bool:
        graph: list[list[int]]= [[] for _ in range(n)]
        for edge in edges:
            graph[edge[0]].append(edge[1])
            graph[edge[1]].append(edge[0])
        queue: deque[int]= deque()
        queue.append(source)
        visited: set[int]= {source}
        while (queue):
            vertices= graph[queue.popleft()]
            for vertex in vertices:
                if (destination==vertex):
                    return True
                elif (vertex not in visited):
                    queue.append(vertex)
                    visited.add(vertex)
        return False


        #     0 1 2
        # 0|  0 1 1
        # 1|  1 0 1
        # 2|  1 1 0


        #     0 1 2 3 4 5
        # 0|  0 1 1 0 0 0
        # 1|  1 0 0 0 0 0
        # 2|  1 0 0 0 0 0
        # 3|  0 0 0 0 1 1
        # 4|  0 0 0 1 0 1
        # 5|  0 0 0 1 1 0