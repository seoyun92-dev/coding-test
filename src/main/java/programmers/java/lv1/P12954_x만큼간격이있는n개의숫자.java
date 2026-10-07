package programmers.java.lv1;

public class P12954_x만큼간격이있는n개의숫자 {
    public long[] solution(int x, int n) {
        long[] answer = new long[n];
        for (int i = 0; i < n; i++) {
            answer[i] = (long) (i + 1) * x;
        }
        return answer;
    }
}
