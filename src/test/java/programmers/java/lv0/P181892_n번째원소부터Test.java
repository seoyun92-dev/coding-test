package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181892_n번째원소부터Test {
    @Test
    void n번째_원소부터() {
        P181892_n번째원소부터 solution = new P181892_n번째원소부터();

        int[] expected = new int[]{6};
        int[] num_list = new int[]{2, 1, 6};

        int[] expected2 = new int[]{2, 1, 7, 5};
        int[] num_list2 = new int[]{5, 2, 1, 7, 5};
        assertArrayEquals(expected, solution.solution(num_list, 3));
        assertArrayEquals(expected2, solution.solution(num_list2, 2));
    }
}