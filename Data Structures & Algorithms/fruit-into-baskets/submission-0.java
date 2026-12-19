class Solution {
    public int totalFruit(int[] fruits) {

        Map<Integer, Integer> fMap = new HashMap<>();
        int res = 0; 
        int low = 0; 

        for (int high = 0; high < fruits.length; high++){

            fMap.put(fruits[high], fMap.getOrDefault(fruits[high], 0) + 1);

            while (fMap.size() > 2){

                if(fMap.get(fruits[low]) == 1){
                    fMap.remove(fruits[low]);
                } else {
                    fMap.replace(fruits[low], fMap.get(fruits[low]) - 1);
                }
                low++;
           }

           int len = high - low + 1; 
           res = Math.max(res, len);
        }

        return res;
    }
}