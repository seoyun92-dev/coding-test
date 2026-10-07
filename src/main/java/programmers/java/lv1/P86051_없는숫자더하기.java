package programmers.java.lv1;

import java.util.Arrays;

public class P86051_없는숫자더하기 {
    public int solution(int[] numbers) {
        int totalSum = (0 + 9) * 10 / 2;
        int sum = Arrays.stream(numbers).sum();
        return totalSum - sum;
    }
}
