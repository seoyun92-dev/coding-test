package programmers.java.lv0;

public class P181934_조건문자열 {
    public int solution(String ineq, String eq, int n, int m) {
        if (n == m) {
            return eq.equals("=") ? 1 : 0;
        }
        if (n > m) {
            return ineq.equals(">") ? 1 : 0;
        }
        return ineq.equals("<") ? 1 : 0;
    }
}
