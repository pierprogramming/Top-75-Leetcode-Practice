
public class Greatest_Common_Divisor_of_Strings_1071 {
    public static String gcdOfStrings(String str1, String str2) {
        StringBuilder sb = new StringBuilder(str2);
        for(int i = str2.length() - 1; i >= 0 ; i--) {
            if(isValid(str1, sb.toString()) && isValid(str2, sb.toString())) {
                return sb.toString();
            }
            sb.deleteCharAt(0);

        }
        return "";
    }

    private static boolean isValid(String str, String divider) {
        StringBuilder sb = new StringBuilder(str);
        while(sb.indexOf(divider) == 0) {
            sb.replace(0, divider.length(), "");
        }

        return sb.isEmpty();
    }
}
