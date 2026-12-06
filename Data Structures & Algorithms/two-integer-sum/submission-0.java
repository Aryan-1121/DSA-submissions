class Solution {
    public int[] twoSum(int[] nums, int target) {
       
       Map<Integer, Integer> remainderMap = new HashMap<>(); 

       for (int i = 0 ; i < nums.length; i++ ) {

        if (remainderMap.containsKey(target - nums[i])){

            return new int[] {remainderMap.get(target - nums[i]), i};
        }
        remainderMap.put(nums[i], i);

       }
       return new int[] {-1, -1};
    }
}
