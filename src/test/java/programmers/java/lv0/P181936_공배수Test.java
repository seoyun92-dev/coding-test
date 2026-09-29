package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181936_공배수Test {
    @Test
    void 공배수() {
        P181936_공배수 solution = new P181936_공배수();

        assertEquals(1, solution.solution(60,2,3));
        assertEquals(0, solution.solution(55,10,5));
    }
}