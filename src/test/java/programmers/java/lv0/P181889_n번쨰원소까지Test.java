package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181889_n번째원소까지Test {
    @Test
    void n번째_원소까지() {
        P181889_n번째원소까지 solution = new P181889_n번째원소까지();

        int[] expected = new int[]{2};
        int[] num_list = new int[]{2, 1, 6};

        int[] expected2 = new int[]{5, 2, 1};
        int[] num_list2 = new int[]{5, 2, 1, 7, 5};

        assertArrayEquals(expected, solution.solution(num_list, 1));
        assertArrayEquals(expected2, solution.solution(num_list2, 3));
    }
}