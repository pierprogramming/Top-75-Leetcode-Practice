public class Max_Avg_Subarray_643 {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg = Integer.MIN_VALUE;
        int left = 0;
        int sum = 0;

        for(int i = 0; i < nums.length; i++) {

            sum += nums[i];
            if(i - left + 1 == k) {
                maxAvg = Math.max(maxAvg, sum);
                sum -= nums[left++];
            }
        }

        return maxAvg / k;
    }
}
