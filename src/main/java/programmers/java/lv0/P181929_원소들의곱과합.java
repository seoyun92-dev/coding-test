package programmers.java.lv0;

import java.util.Arrays;

public class P181929_원소들의곱과합 {
    public int solution(int[] num_list) {
        // 모든 원소들의 합의 제곱
        int sum = Arrays.stream(num_list).sum();

        // 모든 원소들의 곱
        int product = Arrays.stream(num_list).reduce(1, (a, b) -> a * b);
        return product < sum * sum ? 1 : 0;
    }
}
