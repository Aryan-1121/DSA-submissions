class Solution {
    public int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> fMap = new HashMap<>();
        int low = 0; 
        int res = 0; 

        for (int high = 0; high < s.length(); high++) {

            fMap.put(s.charAt(high), fMap.getOrDefault(s.charAt(high), 0) + 1);
            int k = high - low + 1; 
            while (fMap.size() < k) {
                if(fMap.get(s.charAt(low)) == 1){
                    fMap.remove(s.charAt(low));
                } else {
                    fMap.replace(s.charAt(low), fMap.get(s.charAt(low)) - 1);
                }
                low++;
                k = high - low + 1; 
            }
            int len = high - low + 1; 
            res = Math.max(res, len);
        }
        
        return res; 
    }
}
