from collections import deque

def bfs(n: int, m: int, edges: list[list[int]], s: int):
    result= [-1]*(n+1)
    graph: dict[int: list[int]]=  {i: [] for i in range(1, n + 1)}
    for i in range(m):
        [a, b]= edges[i]
        graph[a].append(b)
        graph[b].append(a)
    queue: deque[int]= deque()
    queue.append(s)
    result[s]= 0
    while queue:
        vertex= queue.popleft()
        for e in graph[vertex]:
            if result[e]==-1:
                result[e]= result[vertex]+6
                queue.append(e)
    del result[s]
    del result[0]

    return result