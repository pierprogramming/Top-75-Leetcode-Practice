import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Reverse_Vowels_345 {
    public static String reverseVowels(String s) {
        Set<Character> vowels = new HashSet(List.of('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));

        int l = 0;
        int r = s.length() - 1;
        char[] charArr = s.toCharArray();

        while(l < r) {
            while(l < r && !vowels.contains(charArr[l])) {
                l++;
            }

            while(r > l && !vowels.contains(charArr[r])) {
                r--;
            }

            char temp = charArr[l];
            charArr[l] = charArr[r];
            charArr[r] = temp;

            l++;
            r--;
        }

        return new String(charArr);
    }
}
