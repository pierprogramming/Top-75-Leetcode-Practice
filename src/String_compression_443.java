public class String_compression_443 {
    public int compress(char[] chars) {
        int left = 0;
        int i = 0;
        while(i < chars.length) {
            char c = chars[i];
            int charCount = 0;
            while(i < chars.length && chars[i] == c) {
                i++;
                charCount++;
            }

            chars[left++] = c;

            if(charCount > 1) {
                for(char cc : String.valueOf(charCount).toCharArray()) {
                    chars[left++] = cc;
                }
            }
        }

        return left;
    }
}
