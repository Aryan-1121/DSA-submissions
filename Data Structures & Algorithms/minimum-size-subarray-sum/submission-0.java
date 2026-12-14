class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int minLen = 998899;
        int sum = 0; 
        int low = 0, high = 0; 

        while (high < nums.length) {

            sum = sum + nums[high];

            while (sum >= target) {

                int len = high - low + 1; 
                minLen = Math.min (minLen, len);
                sum = sum - nums[low];
                low++;
            }
            high++;
        }
        
        return minLen == 998899 ? 0 : minLen;
    }
}