class Solution {
    public boolean isAnagram(String s, String t) {
        // try using set or hashmap

        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            if (freqMap.get(ch) != null) {
                freqMap.replace(ch, freqMap.get(ch) + 1);
            } else {
                freqMap.putIfAbsent(ch, 1);
            }
        }

        for (char ch : t.toCharArray()) {
            if (freqMap.get(ch) != null) {
                freqMap.replace(ch, freqMap.get(ch) - 1);
            } else {
                return false;
            }
        }

        for (Integer count : freqMap.values()){
            if (count != 0){
                return false;
            }
        }

        return true;
    }
}
