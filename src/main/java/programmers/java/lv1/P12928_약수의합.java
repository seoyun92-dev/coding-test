package programmers.java.lv1;

/**
 * 풀이:
 * - 약수는 서로 짝을 이루므로 1부터 √n까지만 확인한다.
 * - i가 약수라면 n / i도 약수이므로 두 값을 함께 더한다.
 * - n이 제곱수인 경우 i == n / i가 되므로 같은 약수를 두 번 더하지 않는다.
 *
 * 시간복잡도: O(√n)
 */
public class P12928_약수의합 {
    public int solution(int n) {
        int answer = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                int pair = n / i;

                if (i == pair) {
                    answer += i;
                } else {
                    answer += i + pair;
                }
            }
        }

        return answer;
    }
}
