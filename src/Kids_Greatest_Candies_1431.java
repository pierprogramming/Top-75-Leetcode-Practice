import java.util.ArrayList;
import java.util.List;

public class Kids_Greatest_Candies_1431 {
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int biggest = 0;
        for(int i : candies) {
            biggest = Math.max(biggest, i);
        }

        List<Boolean> result = new ArrayList<>();

        for(int i : candies) {
            result.add(i + extraCandies >= biggest);
        }

        return result;
    }
}
