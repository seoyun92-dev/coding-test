package programmers.java.lv0;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181853_뒤에서5등까지Test {
    P181853_뒤에서5등까지 solution;
    int[] expected;

    @BeforeEach
    void setUp() {
        solution = new P181853_뒤에서5등까지();
        expected = new int[]{1, 4, 12, 14, 15};
    }

    @Test
    void 뒤에서_5등까지() {
        int[] actual = {12, 4, 15, 46, 38, 1, 14};
        assertArrayEquals(expected, solution.solution(actual));
    }
}