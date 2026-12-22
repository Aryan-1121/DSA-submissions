class Solution {
    public String minWindow(String s, String t) {
        
        if (t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> fMap = new HashMap<>();
        for (char ch : t.toCharArray()) {
            fMap.put(ch, fMap.getOrDefault(ch, 0) + 1);
        }

        int low = 0;
        int resStart = 0; 
        int resLen = 999999;

        for (int high = 0; high < s.length(); high++) {

            if (fMap.containsKey(s.charAt(high))) {
                fMap.put(s.charAt(high), fMap.get(s.charAt(high)) - 1);
            }
        

            while (!fMap.values().stream().anyMatch(v -> v > 0)) {

                int len = high - low + 1; 
                if (len < resLen) {
                    resLen = len; 
                    resStart = low;
                }

                if(fMap.containsKey(s.charAt(low))){
                    fMap.replace(s.charAt(low), fMap.get(s.charAt(low)) + 1);
                }
                low++;
            }
        }

        return resLen == 999999 ? "" : s.substring(resStart, resStart + resLen);
    }
}
