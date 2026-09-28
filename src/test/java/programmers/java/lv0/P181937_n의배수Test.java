package programmers.java.lv0;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181937_n의배수Test {
    P181937_n의배수 solution;

    @BeforeEach
    void setUp() {
        solution = new P181937_n의배수();
    }

    @Test
    void n의_배수() {
        assertEquals(1, solution.solution(98,2));
        assertEquals(0, solution.solution(34,3));
    }
}