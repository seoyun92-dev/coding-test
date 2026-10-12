package programmers.java.lv0;

import java.util.Arrays;

public class P181855_문자열묶기 {
    public int solution(String[] strArr) {
        int[] intArr = new int[31];
        for (int i = 0; i < strArr.length; i++) {
            intArr[strArr[i].length()]++;
        }
        return Arrays.stream(intArr).max().getAsInt();
    }
}
