
/**
 * ClimbingStairs
 */
public class ClimbingStairs {

    public int climbStairs(int n) {
        if (n < 4) {
            return n;
        }
        int[] stairs = new int[46];
        stairs[2] = 2;
        stairs[3] = 3;
        for (int i = 4; i < n + 1; i++) {
            stairs[i] = stairs[i - 1] + stairs[i - 2];
        }
        return stairs[n];
    }
}
