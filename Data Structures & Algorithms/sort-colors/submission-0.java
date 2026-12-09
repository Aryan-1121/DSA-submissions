class Solution {
    public void sortColors(int[] nums) {
        
        int low = 0; 
        int mid = 0; 
        int high = nums.length - 1;


// left side (low) is the place where 0 will be present , right (high) will be for 2s. and we will play with mid index and keep on swapping left or right based on the value

        // 0 -> swap (nums[mid] , nums[low]) then low++ & mid++ (we have a new benchmark for 0th location)
        // 1 -> all good, just move to next index -> mid++
        // 2 -> swap (nums[mid], nums[high]) and then high-- (we don't touch mid since we don't know what came from that index we will handle mid in next iteration)

        // break when mid and high collides that means we reached to a point when there is nothing to swap b/w mid and high 

        while (high >= mid) {
            if(nums[mid] == 0){
                swap(nums, mid, low);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {

        int temp = nums[j];
        nums[j] = nums[i];
        nums[i] = temp;
    }
}