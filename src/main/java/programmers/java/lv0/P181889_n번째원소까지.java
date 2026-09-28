package programmers.java.lv0;

import java.util.Arrays;

public class P181889_n번째원소까지 {
    public int[] solution(int[] num_list, int n) {
        return Arrays.copyOfRange(num_list, 0, n); // 끝은 미포함
    }
}
