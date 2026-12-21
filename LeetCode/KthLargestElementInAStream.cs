using System;
using System.Collections.Generic;

public class KthLargest {

    public int k;
    public PriorityQueue<int, int> queue;
    public KthLargest(int k, int[] nums) {
        this.k= k;
        this.queue= new PriorityQueue<int, int>();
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
    }
    
    public int Add(int val) {
        queue.Enqueue(val, val);
        while (queue.Count > k)
        {
            queue.Dequeue();
        }
        return queue.Peek();
    }
}
