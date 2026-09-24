package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120803_두수의차Test {
    @Test
    void 두_수의_차() {
        P120803_두수의차 solution = new P120803_두수의차();

        assertEquals(-1, solution.solution(2,3));
        assertEquals(98, solution.solution(100,2));
    }
}