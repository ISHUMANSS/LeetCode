class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        long sum = 0;

        // 1. Add contribution of each element as the MAXIMUM of subarrays
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (top != -1 && nums[stack[top]] <= curr) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                sum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }

        // 2. Subtract contribution of each element as the MINIMUM of subarrays
        top = -1;
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (top != -1 && nums[stack[top]] >= curr) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                sum -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }

        return sum;
    }
}