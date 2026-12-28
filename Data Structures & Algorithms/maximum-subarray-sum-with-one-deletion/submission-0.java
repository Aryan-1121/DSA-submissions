class Solution {
    public int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete = 0; 
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {

            //  calculating oneDelete Before updating noDelete to take the value of i-1 for noDelete
            oneDelete = Math.max(oneDelete + arr[i], noDelete);
            noDelete = Math.max(noDelete + arr[i], arr[i]);

            ans = Math.max(ans, Math.max(noDelete, oneDelete));
        }

        return ans;
    }
}
