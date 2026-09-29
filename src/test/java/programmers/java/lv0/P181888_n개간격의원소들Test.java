package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181888_n개간격의원소들Test {
    @Test
    void n개_간격의_원소들() {
        P181888_n개간격의원소들 solution = new P181888_n개간격의원소들();

        int[] expected = {4, 6, 7};
        int[] num_list = {4, 2, 6, 1, 7, 6};

        int[] expected2 = {4, 7};
        int[] num_list2 = {4, 2, 6, 1, 7, 6};

        assertArrayEquals(expected, solution.solution(num_list, 2));
        assertArrayEquals(expected2, solution.solution(num_list2, 4));
    }

}