class Solution {
    public boolean isArraySpecial(int[] nums) {
        
        if (nums.length == 1){
            return true;
        }

        int count = 0; 
        for (int i = 1; i < nums.length; i++) {

            if ((nums[i] % 2 == 0) != (nums[i -1] % 2 == 0)){
                count++;
            } else {
                break;
            }
        }

        return count == nums.length - 1 ? true : false; 

    }

}