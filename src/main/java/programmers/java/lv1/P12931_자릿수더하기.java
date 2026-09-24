package programmers.java.lv1;

/**
 * 풀이:
 * - 숫자의 자릿수를 구한 뒤 높은 자릿수부터 하나씩 분리해서 더했다.
 * - 10의 거듭제곱으로 나누어 현재 자릿수의 값을 구하고,
 *   계산한 자릿수는 원래 숫자에서 제거하는 방식으로 구현했다.
 *
 * 개선점:
 * - 자릿수를 구하기 위해 String 변환이 필요하고 Math.pow()까지 사용해 로직이 복잡하다.
 * - n % 10으로 마지막 자릿수를 구하고 n / 10으로 제거하면 더 단순하게 구현할 수 있다.
 */
public class P12931_자릿수더하기 {
    public int solution(int n) {
        int answer = 0;
        String s = String.valueOf(n);
        for (int i = s.length(); i > 0 ; i--) {
            int num = (int) Math.floor(n / Math.pow(10, i - 1));
            n -= (int) (num * Math.pow(10, i - 1));
            answer += num;
        }
        return answer;
    }

    /**
     * 풀이:
     * - n % 10으로 마지막 자릿수를 구해 합산한다.
     * - n / 10으로 마지막 자릿수를 제거한다.
     * - n이 0이 될 때까지 반복한다.
     *
     * 배운 점:
     * - 숫자의 각 자릿수를 분리할 때 % 10과 / 10을 활용할 수 있다.
     */
    // 123 % 10 = 3  → answer = 3
    // 123 / 10 = 12
    //
    // 12 % 10 = 2   → answer = 5
    // 12 / 10 = 1
    //
    // 1 % 10 = 1    → answer = 6
    // 1 / 10 = 0    → 종료
    public int solution2(int n) {
        int answer = 0;
        while (n != 0) {
            answer += n % 10;
            n /= 10;
        }
        return answer;
    }
}
