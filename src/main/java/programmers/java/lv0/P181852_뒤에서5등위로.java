package programmers.java.lv0;

import java.util.Arrays;

public class P181852_뒤에서5등위로 {
    public int[] solution(int[] num_list) {
        int[] sorted = Arrays.stream(num_list).sorted().toArray();
        return Arrays.copyOfRange(sorted, 5, sorted.length);
    }
}
