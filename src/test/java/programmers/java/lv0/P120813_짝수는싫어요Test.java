package programmers.java.lv0;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class P120813_짝수는싫어요Test {
    P120813_짝수는싫어요 solution;
    int[] expected;

    @BeforeEach
    void setUp() {
        solution = new P120813_짝수는싫어요();
        expected = new int[]{1, 3, 5, 7, 9};
    }

    @Test
    void 짝수는_싫어요() {
        assertArrayEquals(expected, solution.solution(10));
    }

}