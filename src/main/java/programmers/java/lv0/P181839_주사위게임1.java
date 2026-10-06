package programmers.java.lv0;

public class P181839_주사위게임1 {
    public int solution(int a, int b) {
        boolean aOdd = a % 2 != 0;
        boolean bOdd = b % 2 != 0;

        // 둘 다 홀수
        if (aOdd && bOdd) {
            return a*a + b*b;
        }
        // 둘 다 짝수
        if (!aOdd && !bOdd) {
            return Math.abs(a - b);
        }
        // 둘 중 하나 홀수
        return 2 * ( a + b);
    }
}
