class Solution {
    public int removeDuplicates(int[] nums) {

        int sp = 0; 
        int fp = 1; 
        int l = nums.length; 
        
        while (fp < l){

            if(nums[sp] == nums[fp]){
                fp++;
            } else {
                nums[sp + 1] = nums[fp];
                sp++;
                fp++;
            }
        }

        return sp+1;
    }
}