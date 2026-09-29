package programmers.java.lv0;

public class P181849_문자열정수의합 {
    public int solution(String num_str) {
        int strToInt = Integer.parseInt(num_str);
        int answer = 0;
        while (strToInt > 0) {
            // 1234 / 10 = 123...4
            // 123 / 10 = 12...3
            answer += strToInt % 10;
            strToInt /= 10;
        }
        return answer;
    }

    public int solution2(String num_str) {
        int answer = 0;
        for (char c : num_str.toCharArray()) {
            answer += c - '0';
        }
        return answer;
    }
}
