package programmers.java.lv0;

import java.util.Arrays;

public class P120862_최댓값만들기2 {
    public int solution(int[] numbers) {
        int[] sorted = Arrays.stream(numbers).sorted().toArray();
        int prod1 = sorted[0] * sorted[1];
        int prod2 = sorted[sorted.length - 2] * sorted[sorted.length - 1];
        return Math.max(prod1, prod2);
    }
}
