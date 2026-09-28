package programmers.java.lv0;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181920_카운트업Test {
    P181920_카운트업 solution;
    int[] expected;

    @BeforeEach
    void setUp() {
        solution = new P181920_카운트업();
        expected = new int[]{3, 4, 5, 6, 7, 8, 9, 10};
    }

    @Test
    void 카운트_업() {
        assertArrayEquals(expected, solution.solution(3,10));
        assertArrayEquals(expected, solution.solution2(3,10));
    }

}