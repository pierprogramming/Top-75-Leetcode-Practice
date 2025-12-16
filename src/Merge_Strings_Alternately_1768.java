public class Merge_Strings_Alternately_1768 {
    public static String mergeAlternately(String word1, String word2) {
        int index = 0;
        StringBuilder sb = new StringBuilder();
        
        while(index < word1.length() || index < word2.length()) {
            if(index < word1.length()) {
                sb.append(word1.charAt(index));
            }

            if(index < word2.length()) {
                sb.append(word2.charAt(index));
            }

            index++;
        }

        return sb.toString();
    }
}
