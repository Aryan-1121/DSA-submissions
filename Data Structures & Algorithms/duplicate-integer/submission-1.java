class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        int l = nums.length;
        // Map<Integer, Integer> freqMap = new HashMap<>();

        // for(int element : nums){ 
        //     if (freqMap.containsKey(element)){
        //         return true; 
        //     }
        //     freqMap.put(element, 1);
        // }

        // return false;

        Set<Integer> freqSet = new HashSet<>();
        for(int element : nums) {
            if(freqSet.contains(element)){
                return true;
            }
            freqSet.add(element);
        }
        return false;
    }
}