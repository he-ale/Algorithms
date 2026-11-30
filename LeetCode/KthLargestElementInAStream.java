
import java.util.PriorityQueue;

public class KthLargestElementInAStream {

    PriorityQueue<Integer> pq;
    int k;

    public KthLargestElementInAStream(int k, int[] nums) {
        pq = new PriorityQueue<>();
        this.k = k;
        for (int num : nums) {
            pq.add(num);
        }

        while (pq.size() > k) {
            pq.poll();
        }
    }

    public int add(int val) {
        pq.add(val);
        while (pq.size() > k) {
            pq.poll();
        }
        return pq.peek();
    }
}
