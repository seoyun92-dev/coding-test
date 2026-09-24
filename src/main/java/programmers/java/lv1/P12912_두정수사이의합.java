package programmers.java.lv1;

/**
 * 배운 점:
 * - 연속된 정수의 합은 등차수열의 합 공식으로 O(1)에 구할 수 있다.
 * - long 캐스팅은 연산 결과보다 연산 전에 적용해야 오버플로우를 방지할 수 있다.
 */
public class P12912_두정수사이의합 {
    // 일반적인 방법
    public long solution(int a, int b) {
        int large = a, small = b;
        long answer = 0;
        if (a < b) {
            large = b;
            small = a;
        }
        for (int i = small; i <= large ; i++) {
            answer += i;
        }
        return answer;
    }

    // 등차수열 활용
    public long solution2(int a, int b) {
        return ((long) a + b) * (Math.abs(a - b) + 1) / 2;
    }
}
