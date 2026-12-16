from collections import deque

def monkAndTheIslands(graph: dict[int: list[int]], goal: int):
    queue= deque()
    queue.append((1, 0))
    visited= set()
    visited.add(1)
    rs= 0 
    while (queue):
        (value, steps)= queue.popleft()
        if (value==goal):
            rs= steps
            break
        for vertex in graph[value]:
            if (vertex not in visited):
                queue.append((vertex, steps+1))
                visited.add(vertex)
    return rs

if __name__ == "__main__":
    T= int(input())
    for t in range(T):
        [N, M]= [int(e) for e in input().split(" ")]
        graph: dict[int: list[int]]= {}
        for m in range(M):
            [a, b]= [int(e) for e in input().split(" ")]
            graph[a]= graph.get(a, [])
            graph[a].append(b)
            graph[b]= graph.get(b, [])
            graph[b].append(a)
        print(monkAndTheIslands(graph, N))