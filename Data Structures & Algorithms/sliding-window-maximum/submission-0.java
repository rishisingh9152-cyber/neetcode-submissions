

class Solution {

    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] result = new int[n - k + 1];

        // Max Heap: stores {value, index}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        for (int i = 0; i < n; i++) {

            // Add current element
            pq.offer(new int[]{nums[i], i});

            // Calculate current window start
            int start = i - k + 1;

            // Remove expired elements from heap
            while (!pq.isEmpty() && pq.peek()[1] < start) {
                pq.poll();
            }

            // Store maximum when window is complete
            if (i >= k - 1) {
                result[start] = pq.peek()[0];
            }
        }

        return result;
    }
}