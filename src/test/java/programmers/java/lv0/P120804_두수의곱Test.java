package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120804_두수의곱Test {
    @Test
    void 두_수의_곱() {
        P120804_두수의곱 solution = new P120804_두수의곱();

        assertEquals(12, solution.solution(3, 4));
        assertEquals(513, solution.solution(27, 19));
    }
}