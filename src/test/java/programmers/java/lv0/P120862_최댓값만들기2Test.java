package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120862_최댓값만들기2Test {
    @Test
    void 최댓값_만들기_2() {
        P120862_최댓값만들기2 solution = new P120862_최댓값만들기2();

        assertEquals(15, solution.solution(new int[]{1, 2, -3, 4, -5}));
        assertEquals(240, solution.solution(new int[]{0, -31, 24, 10, 1, 9}));
        assertEquals(600, solution.solution(new int[]{10, 20, 30, 5, 5, 20, 5}));
    }
}