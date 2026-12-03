from typing import List
from collections import deque
class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        islands= 0
        for i in range(len(grid)):
            for j in range(len(grid[0])):
                if (grid[i][j] == '1'):
                    islands+= 1
                    queue= deque()
                    mySet= set()
                    queue.append((i,j))
                    mySet.add((i,j))
                    while (queue):
                        (k, l)= queue.popleft()
                        grid[k][l]= "0"
                        if k+1 < len(grid) and grid[k+1][l]=="1" and (k+1,l) not in mySet :
                            queue.append((k+1, l))
                            mySet.add((k+1, l))
                        if k-1 > -1 and grid[k-1][l]=="1" and (k-1,l) not in mySet:
                            queue.append((k-1, l))
                            mySet.add((k-1, l))
                        if l-1 > -1 and grid[k][l-1]=="1" and (k,l-1) not in mySet:
                            queue.append((k, l-1))
                            mySet.add((k, l-1))
                        if l+1 < len(grid[0]) and grid[k][l+1]=="1" and (k,l+1) not in mySet:
                            queue.append((k, l+1))
                            mySet.add((k, l+1))
        return islands
