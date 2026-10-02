package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181928_이어붙인수Test {

    @Test
    void 이어_붙인_수() {
        P181928_이어붙인수 solution = new P181928_이어붙인수();

        int[] num_list = {3, 4, 5, 2, 1};

        assertEquals(393, solution.solution(num_list));

    }

}