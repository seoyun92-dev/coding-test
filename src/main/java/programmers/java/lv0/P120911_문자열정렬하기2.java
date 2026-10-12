package programmers.java.lv0;

import java.util.stream.Collectors;

public class P120911_문자열정렬하기2 {
    public String solution(String my_string) {
        return my_string.toLowerCase()
                .chars()
                .sorted()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }

    public String solution2(String my_string) {
        return my_string.toLowerCase()
                .chars()
                .sorted()
                .mapToObj(value -> String.valueOf((char) value))
                .collect(Collectors.joining());
    }
}
