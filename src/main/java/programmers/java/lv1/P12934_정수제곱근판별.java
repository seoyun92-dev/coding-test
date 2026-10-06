package programmers.java.lv1;

public class P12934_정수제곱근판별 {
    public long solution(long n) {
        long sqrt = (long) Math.sqrt(n);
        if (sqrt * sqrt == n) {
            return (sqrt + 1) * (sqrt + 1);
        }
        return -1;
    }
}
