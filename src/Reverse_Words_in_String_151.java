public class Reverse_Words_in_String_151 {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != ' ') {
                int start = i;
                while(i < s.length() && s.charAt(i) != ' ') {
                    i++;
                }

                sb.insert(0, s.substring(start, i));
                sb.insert(0, " ");
            }
        }

        return sb.toString().trim();
    }
}
