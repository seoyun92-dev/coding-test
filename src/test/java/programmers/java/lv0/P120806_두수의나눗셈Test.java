package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120806_두수의나눗셈Test {
    @Test
    void 두_수의_나눗셈() {
        P120806_두수의나눗셈 solution = new P120806_두수의나눗셈();

        assertEquals(1500, solution.solution(3, 2));
        assertEquals(2333, solution.solution(7,3));
        assertEquals(62, solution.solution(1,16));
    }
}