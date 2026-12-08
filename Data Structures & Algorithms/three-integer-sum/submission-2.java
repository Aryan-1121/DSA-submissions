class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        int len = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int resultCount = 0;
        for (int i = 0; i < nums.length; i++){
            if (i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            int j = i + 1; 
            int k = nums.length - 1;
            int target = nums[i] * -1;
            while (k > j){

                if (nums[k] + nums[j] == target){

                    result.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k])));
                    j++;
                    while (nums[j] == nums[j-1] && j < nums.length - 1){
                        j++;
                    }
                    k--;
                } else if (nums[k] + nums[j] > target) {
                    k--;
                } else {
                    j++;
                }

            }
        }

        return result;
    }

    // public int incrementTillDiff(int[] nums, int key) {

    //     int counter = 0; 
    //     for (int i = key ; i < nums.length; i++) {
    //         if (nums[i] == nums[i+1]){
    //             counter++;
    //         } else {
    //             return counter;
    //         }
    //     }

    //     return counter;
    // }
}
