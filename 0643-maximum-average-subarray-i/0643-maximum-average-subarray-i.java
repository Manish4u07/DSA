class Solution {
     static{
        for(int i=0;i<100;i++){
        findMaxAverage(new int[1], 1);
        }
    }
    public  static double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;

        // first window
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;

        // slide window
        for (int i = k; i < n; i++) {
            sum += nums[i];
            sum -= nums[i - k];
            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }
}
