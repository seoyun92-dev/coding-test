package programmers.java.lv1;

import java.util.stream.IntStream;

public class P12919_서울에서김서방찾기 {
    public String solution(String[] seoul) {
        for (int i = 0; i < seoul.length; i++) {
            if (seoul[i].equals("Kim")) {
                return "김서방은 " + i + "에 있다";
            }
        }
        return "";
    }

    public String solution2(String[] seoul) {
        int pos = IntStream.range(0, seoul.length)
                .filter(i -> seoul[i].equals("Kim"))
                .findFirst()
                .orElse(-1);
        return "김서방은 " + pos + "에 있다";
    }
}
