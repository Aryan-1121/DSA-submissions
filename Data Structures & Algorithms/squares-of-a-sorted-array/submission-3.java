class Solution {
    public int[] sortedSquares(int[] nums) {
        if (nums[0] >= 0 || nums.length == 1) {
            return square(nums);
        } else if (nums[nums.length - 1] < 0) {
            return reverse(square(nums));
        }

        int pivot = 0;
        int result[] = new int[nums.length];
        int resIndex = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= 0) {
                pivot = i;
                break;
            }
        }
        int negPointer = pivot - 1;
        int posPointer = pivot;
        while (negPointer >= 0 && posPointer < nums.length) {

            int negSq = nums[negPointer] * nums[negPointer];
            int posSq = nums[posPointer] * nums[posPointer];

            if (negSq > posSq) {
                result[resIndex] = posSq;
                resIndex++;
                posPointer++;
            } else {
                result[resIndex] = negSq;
                resIndex++;
                negPointer--;
            }
        }

        while (negPointer >= 0) {
            result[resIndex] = nums[negPointer] * nums[negPointer];
            resIndex++;
            negPointer--;
        }
        while (posPointer < nums.length) {
            result[resIndex] = nums[posPointer] * nums[posPointer];
            resIndex++;
            posPointer++;
        }

        return result;
    }

    public int[] square(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * nums[i];
        }
        return nums;
    }

    public int[] reverse(int[] array) {
        if (array == null || array.length < 1) {
            return new int[] {-999};
        }
        int left = 0;
        int right = array.length - 1;

        while (left < right) {

            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }

        return array;
    }
}