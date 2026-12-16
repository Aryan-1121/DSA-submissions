class Solution {
    public int[] replaceElements(int[] arr) {
        
        int rightMax = arr[arr.length - 1];
        int max = rightMax;
        arr[arr.length - 1] = -1; 

        if (arr.length > 1) {
            for (int i = arr.length - 2  ; i >= 0; i--) {

                if (arr[i] > max) {
                    max = arr[i];
                    arr[i] = rightMax; 
                    rightMax = max;
                } else {
                    arr[i] = rightMax;
                }
            }
        }

        return arr;
    }
}