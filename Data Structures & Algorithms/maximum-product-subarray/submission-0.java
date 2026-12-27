class Solution {
    public int maxProduct(int[] nums) {

        int maxAtIndex = nums[0];
        int minAtIndex = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int v1 = nums[i];
            int v2 = nums[i] * maxAtIndex;
            int v3 = nums[i] * minAtIndex;

            maxAtIndex = Math.max(v1, Math.max(v2, v3));
            minAtIndex = Math.min(v1, Math.min(v2, v3));

            ans = Math.max(ans, maxAtIndex);
        }
        return ans;

    }
}