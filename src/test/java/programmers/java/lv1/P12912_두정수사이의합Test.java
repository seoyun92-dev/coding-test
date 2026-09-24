package programmers.java.lv1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P12912_두정수사이의합Test {

    P12912_두정수사이의합 solution;

    @BeforeEach
    void setUp() {
        solution = new P12912_두정수사이의합();
    }

    @Test
    void 반복문_풀이() {
        assertEquals(12, solution.solution(3,5));
        assertEquals(3, solution.solution(3,3));
        assertEquals(12, solution.solution(5,3));
    }

    @Test
    void 등차수열_풀이() {
        assertEquals(12, solution.solution2(3,5));
        assertEquals(3, solution.solution2(3,3));
        assertEquals(12, solution.solution2(5,3));
    }
}