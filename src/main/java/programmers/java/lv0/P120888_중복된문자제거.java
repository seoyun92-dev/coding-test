package programmers.java.lv0;

public class P120888_중복된문자제거 {
    public String solution(String my_string) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < my_string.length(); i++) {
            String str = String.valueOf(my_string.charAt(i));
            if (sb.indexOf(str) == -1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
