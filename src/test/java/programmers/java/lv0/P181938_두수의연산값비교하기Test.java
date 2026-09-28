package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181938_두수의연산값비교하기Test {
    @Test
    void 두_수의_연산값_비교하기() {
        P181938_두수의연산값비교하기 solution = new P181938_두수의연산값비교하기();

        assertEquals(364, solution.solution(2,91));
        assertEquals(912, solution.solution(91,2));
    }

}