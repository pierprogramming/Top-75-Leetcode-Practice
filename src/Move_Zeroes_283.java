public class Move_Zeroes_283 {
    public void moveZeroes(int[] nums) {
        int left = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != 0) {
                // int temp = nums[left];
                nums[left] = nums[i];
                // nums[i] = temp;
                left++;
            }
        }

        for(int i = left; i < nums.length; i++) {
            nums[i] = 0;
        }
    }
}
