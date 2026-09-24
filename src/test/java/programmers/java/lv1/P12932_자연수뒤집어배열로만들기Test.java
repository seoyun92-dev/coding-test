package programmers.java.lv1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P12932_자연수뒤집어배열로만들기Test {
    P12932_자연수뒤집어배열로만들기 solution;
    int[] expected;

    @BeforeEach
    void setUp() {
        solution = new P12932_자연수뒤집어배열로만들기();
        expected = new int[]{5, 4, 3, 2, 1};
    }
    @Test
    void 자연수_뒤집어_배열로_만들기() {
//        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, solution.solution(12345));
        assertArrayEquals(expected, solution.solution(12345));
    }

    @Test
    void 자연수_뒤집어_배열로_만들기2() {
        assertArrayEquals(expected, solution.solution2(12345));
    }

}