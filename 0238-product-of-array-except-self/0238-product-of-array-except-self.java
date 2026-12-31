class Solution {
    public int[] productExceptSelf(int[] nums) {

        int countZero = 0;
        int product = 1;

        for (int n : nums) {

            if (n == 0)
                countZero++;

            if (countZero >= 2) {
                for (int i = 0; i < nums.length; i++) {
                    nums[i] = 0;
                }

            }
        }

        if (countZero == 0) {
            for (int n : nums) {
                product *= n;
            }
            for (int i = 0; i < nums.length; i++) {
                nums[i] = product / nums[i];
            }
        } else if (countZero == 1){

            for (int n : nums) {
                if (n == 0)
                    continue;
                product *= n;
            }
            for (int i = 0; i < nums.length; i++) {

                if (nums[i] != 0) {
                    nums[i] = 0;
                } else {
                    nums[i] = product;
                }

            }

        }

        return nums;

    }
}