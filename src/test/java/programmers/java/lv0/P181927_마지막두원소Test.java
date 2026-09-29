package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181927_마지막두원소Test {
    @Test
    void 마지막_두_원소 () {
        P181927_마지막두원소 solution = new P181927_마지막두원소();

        int[] num_list = {2, 1, 6};
        int[] expected = {2, 1, 6, 5};

        int[] num_list2 = {5, 2, 1, 7, 5};
        int[] expected2 = {5, 2, 1, 7, 5, 10};

        assertArrayEquals(expected, solution.solution(num_list));
        assertArrayEquals(expected2, solution.solution(num_list2));
    }
}