class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        long sum = 0;
        long maxSum = 0;

        for (int i = 0; i < nums.length; i++) {
            // Add incoming element
            sum += nums[i];
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);

            // Remove outgoing element when window exceeds size k
            if (i >= k) {
                int outgoing = nums[i - k];
                sum -= outgoing;
                int count = freq.get(outgoing);
                if (count == 1) {
                    freq.remove(outgoing);
                } else {
                    freq.put(outgoing, count - 1);
                }
            }

            // Update answer only when window has length k and all elements are distinct
            if (i >= k - 1 && freq.size() == k) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}