
public class HouseRobber {

    /*
        nums= [2, 7, 9, 3, 1]
        dp=   [2, 0, 0, 0, 0]=> [2, 7, 0, 0, 0]
        dp=   [2, 7, 11, 0, 0]
        dp=   [2, 7, 11, 11, 0]
        dp=   [2, 7, 11, 11, 12]
        rs= dp[5]
     */
    public int rob(int[] nums) {
        if (nums.length < 3) {
            if (nums.length == 1) {
                return nums[0];
            }
            return Math.max(nums[0], nums[1]);
        }
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[1], nums[0]);
        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(nums[i] + dp[i - 2], dp[i - 1]);
        }
        return dp[nums.length - 1];
    }
}
