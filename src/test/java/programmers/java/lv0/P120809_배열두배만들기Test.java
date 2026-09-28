package programmers.java.lv0;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120809_배열두배만들기Test {
    P120809_배열두배만들기 solution;
    int[] expected;

    @BeforeEach
    void setUp() {
        solution = new P120809_배열두배만들기();
        expected = new int[]{2, 4, 6, 8, 10};
    }

    @Test
    void 배열_두_배_만들기() {
        int[] actual = {1, 2, 3, 4, 5};
        assertArrayEquals(expected, solution.solution(actual));
        assertArrayEquals(expected, solution.solution2(actual));
    }
}