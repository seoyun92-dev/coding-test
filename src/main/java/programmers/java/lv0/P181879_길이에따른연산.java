package programmers.java.lv0;

import java.util.Arrays;

public class P181879_길이에따른연산 {
    public int solution(int[] num_list) {
        if (num_list.length >= 11) {
            return Arrays.stream(num_list).reduce(0, (a, b) -> a + b);
        } else {
            return Arrays.stream(num_list).reduce(1, (a, b) -> a * b);
        }
    }
}
