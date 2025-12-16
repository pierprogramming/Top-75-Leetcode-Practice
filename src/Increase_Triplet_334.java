public class Increase_Triplet_334 {
    public boolean increasingTriplet(int[] nums) {
        int one = Integer.MAX_VALUE;
        int two = Integer.MAX_VALUE;

        for(int i : nums) {
            if(one >= i) one = i;
            else if(two >= i) two = i;
            else return true;
        }

        return false;
    }
}
