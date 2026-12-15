using System;
using System.Collections.Generic;

public class Solution {
    public int FindKthLargest(int[] nums, int k) {
        var queue= new PriorityQueue<int, int>();

        foreach (var num in nums)
        {
            if (queue.Count == k)
            {
                queue.EnqueueDequeue(num, num);
            }
            else
            {
                queue.Enqueue(num, num);
            }
        }
        return queue.Peek();
    }
}