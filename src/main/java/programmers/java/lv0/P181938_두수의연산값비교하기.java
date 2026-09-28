package programmers.java.lv0;

public class P181938_두수의연산값비교하기 {
    public int solution(int a, int b) {
        String str = String.valueOf(a) + String.valueOf(b);
        int strToInt = Integer.parseInt(str);
        return Math.max(strToInt, 2 * a * b);
    }
}
