package programmers.java.lv0;

import java.util.Arrays;

public class P181866_문자열잘라서정렬하기 {
    public String[] solution(String myString) {
        String[] strArr = myString.split("x");
        strArr = Arrays.stream(strArr)
                .filter(str -> !str.isEmpty())
                .toArray(String[]::new);
        Arrays.sort(strArr);
        return strArr;
    }
}
