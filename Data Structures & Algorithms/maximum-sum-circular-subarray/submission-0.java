class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxi = nums[0];
        int mini = nums[0];
        int maxiAns = nums[0];
        int miniAns = nums[0];
        int totalSum = 0;

        //  get the total Sum of Arr
        for (int element : nums) {
            totalSum += element;
        }

        for (int i = 1; i < nums.length; i++) {
            maxi = Math.max(maxi + nums[i], nums[i]);
            maxiAns = Math.max(maxi, maxiAns);
            mini = Math.min(mini + nums[i], nums[i]);
            miniAns = Math.min(mini, miniAns);

            // System.out.println("i = " + i + "\t maxi = " + maxi + "\t maxiAns = " + maxiAns + "\t mini = " + mini + "\t miniAns = " + miniAns);
        }

        int reverseMini = Integer.MIN_VALUE;
        if (totalSum != miniAns) {
            reverseMini = totalSum - miniAns;
        }

        // System.out.println("\n\n\n\n\n");
        // System.out.println("maxi = " + maxi + "\n mini = " + mini + "\n totalSUm = " + totalSum
        //     + "\n reverseMini = " + reverseMini);
        return Math.max(maxiAns, reverseMini);
    }
}