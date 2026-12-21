class Solution {
    public long hourCal(int mid, int[] a) {
        long hour = 0;
        for (int num : a) {
            hour += (long) (num + mid - 1) / mid;
        }
        return hour;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for (int n : piles) {
            high = Math.max(high, n);
        }

        int result = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hour = hourCal(mid, piles);
            if (hour <= h) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }
}