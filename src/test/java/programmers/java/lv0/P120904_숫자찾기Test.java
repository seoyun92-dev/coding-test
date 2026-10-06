package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120904_숫자찾기Test {
    @Test
    void 숫자_찾기() {
        P120904_숫자찾기 solution = new P120904_숫자찾기();

        assertEquals(3, solution.solution(29183, 1));
        assertEquals(4, solution.solution(232443, 4));
        assertEquals(-1, solution.solution(123456, 7));
    }

}