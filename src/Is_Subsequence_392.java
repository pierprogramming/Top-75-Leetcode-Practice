public class Is_Subsequence_392 {
    public boolean isSubsequence(String s, String t) {
        if(s.isEmpty()) return true;
        if(s.length() > t.length()) return false;

        int sI = 0;
        for(int i = 0; i < t.length(); i++) {
            if(t.charAt(i) == s.charAt(sI)) {
                sI++;

                if(sI > s.length() - 1) return true;
            }
        }

        return false;
    }
}
