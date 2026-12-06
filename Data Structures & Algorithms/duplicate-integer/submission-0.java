class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        int l = nums.length;
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int element : nums){ 
            if (freqMap.containsKey(element)){
                return true; 
            }
            freqMap.put(element, 1);
        }

        return false;
    }
}