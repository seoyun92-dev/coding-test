package programmers.java.lv1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P12931_자릿수더하기Test {

    P12931_자릿수더하기 solution;

    @BeforeEach
    void setUp() {
        solution = new P12931_자릿수더하기();
    }

    @Test
    void 자릿수_더하기() {
        assertEquals(6, solution.solution(123));
        assertEquals(24, solution.solution(987));
    }

    @Test
    void 자릿수_더하기2() {
        assertEquals(6, solution.solution2(123));
        assertEquals(24, solution.solution2(987));
    }
}