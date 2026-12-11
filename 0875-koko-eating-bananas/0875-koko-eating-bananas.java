class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int min = 1;
        int max = 0;

        for (int n : piles) {
            max = Math.max(max, n);
        }

        while (min < max) {

            int mid = min + (max - min) / 2;

            if (logic(piles, mid) <= h) {
                max = mid;
            } else {
                min = mid + 1;
            }
        }

        return min;
    }

    private long logic(int[] arr, int b) {

        long count = 0;

        for (int n : arr) {
            count += (n + (long)b - 1) / b;
        }

        return count;
    }
}