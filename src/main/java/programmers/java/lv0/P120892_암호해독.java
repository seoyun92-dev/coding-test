package programmers.java.lv0;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class P120892_암호해독 {
    public String solution(String cipher, int code) {
        String answer = "";
        char[] charArr = cipher.toCharArray();
        for (int i = code - 1; i < charArr.length; i += code) {
            answer += charArr[i];
        }
        return answer;
    }

    public String solution2(String cipher, int code) {
        StringBuilder answer  = new StringBuilder();
        char[] charArr = cipher.toCharArray();
        for (int i = code - 1; i < charArr.length; i += code) {
            answer.append(charArr[i]);
        }
        return answer.toString();
    }

    public String solution3(String cipher, int code) {
        return IntStream.range(0, cipher.length())
                .filter(i -> (i + 1) % code == 0)
                .mapToObj(cipher::charAt)
                .map(String::valueOf)
                .collect(Collectors.joining());
    }
}
