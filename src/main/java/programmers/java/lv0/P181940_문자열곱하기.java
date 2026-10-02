package programmers.java.lv0;

public class P181940_문자열곱하기 {
    public String solution(String my_string, int k) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            sb.append(my_string);
        }
        return sb.toString();
    }

    public String solution2(String my_string, int k) {
        return my_string.repeat(k);
    }
}
