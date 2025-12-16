import java.util.Arrays;

public class Max_Number_K_Pairs {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        int count = 0;
        while(left < right) {
            if(nums[left] + nums[right] == k) {
                count++;
                left++;
                right--;
            } else if(k - nums[left] > nums[right]) {
                left++;
            } else {
                right --;
            }
        }
        return count;
    }
}
