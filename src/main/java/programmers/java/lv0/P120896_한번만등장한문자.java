package programmers.java.lv0;

import java.util.stream.Collectors;

public class P120896_한번만등장한문자 {
    public String solution(String s) {
        return s.chars()
                .filter(value -> s.indexOf(value) == s.lastIndexOf(value))
                .sorted()
                .mapToObj(value -> String.valueOf((char) value))
                .collect(Collectors.joining());
    }
}
