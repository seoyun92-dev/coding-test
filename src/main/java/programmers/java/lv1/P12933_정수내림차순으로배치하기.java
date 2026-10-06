package programmers.java.lv1;

import java.util.Arrays;

public class P12933_정수내림차순으로배치하기 {
    public long solution(long n) {
        char[] chars = String.valueOf(n).toCharArray();
        Arrays.sort(chars);

        for (int i = 0; i < chars.length / 2; i++) {
            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = temp;
        }

        return Long.parseLong(new String(chars));
    }
}
