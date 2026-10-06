package programmers.java.lv0;

import java.util.Arrays;

public class P120811_중앙값구하기 {
    public int solution(int[] array) {
        int[] sorted = Arrays.stream(array).sorted().toArray();
        return sorted[(array.length-1)/2];
    }
}
