package programmers.java.lv1;

public class P12916_문자열내p와y의개수 {
    boolean solution(String s) {
        char[] chars = s.toLowerCase().toCharArray();
        int count = 0;
        for (char c : chars) {
            if (c == 'p') {
                count++;
            }
            if (c == 'y') {
                count--;
            }
        }
        return count == 0;
    }
}
