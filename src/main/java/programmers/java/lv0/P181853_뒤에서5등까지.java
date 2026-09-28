package programmers.java.lv0;

import java.util.Arrays;

public class P181853_뒤에서5등까지 {
    public int[] solution(int[] num_list) {
        return Arrays.copyOf(Arrays.stream(num_list).sorted().toArray(),5);
    }
}
