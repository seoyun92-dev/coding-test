package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120807_숫자비교Test {
    @Test
    void 숫자_비교() {
        P120807_숫자비교 solution = new P120807_숫자비교();

        assertEquals(-1, solution.solution(2, 3));
        assertEquals(1, solution.solution(11,11));
        assertEquals(-1, solution.solution(7,99));
    }
}