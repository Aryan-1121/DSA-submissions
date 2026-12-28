class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int maxi = nums[0];
        int mini = nums[0];
        int ans = Math.abs(nums[0]);

        for (int i = 1; i < nums.length; i++) {

            maxi = Math.max(maxi + nums[i], nums[i]);
            mini = Math.min(mini + nums[i], nums[i]);

            ans = Math.max(ans, Math.max(maxi, Math.abs(mini)));
        }

        return ans;
    }
}
