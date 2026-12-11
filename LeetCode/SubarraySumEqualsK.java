
import java.util.HashMap;

public class SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        int count = 0;
        HashMap<Integer, Integer> register = new HashMap<>();
        register.put(0, 1);
        int sum = 0;
        for (int num : nums) {
            sum += num;
            int prefix = sum - k;

            if (register.containsKey(prefix)) {
                count += register.get(prefix);
            }
            if (register.containsKey(sum)) {
                register.put(sum, register.get(sum) + 1);
            } else {
                register.put(sum, 1);
            }
        }

        return count;
    }
}
