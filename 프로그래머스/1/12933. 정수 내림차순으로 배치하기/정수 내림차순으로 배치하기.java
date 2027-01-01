import java.util.*;

class Solution {
    public long solution(long n) {
        String answer = "";
        String str = String.valueOf(n);
        String[] s = str.split("");
        
        Arrays.sort(s);
        
        for (int i = str.length() - 1; i >= 0; i--) {
            answer += s[i];
        }
        
        return Long.parseLong(answer);
    }
}