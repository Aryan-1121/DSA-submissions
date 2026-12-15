class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int maxOnes = 0; 
        int temp = 0;

        for (int i = 0; i < nums.length; i++) {

            if(nums[i] == 1){
                temp++;
            }
            maxOnes = Math.max(maxOnes, temp);
            if(nums[i] == 0){
                temp = 0;
            }
        }
        
        return maxOnes;
    }
}