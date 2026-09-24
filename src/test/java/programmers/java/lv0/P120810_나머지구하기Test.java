package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120810_나머지구하기Test {
    @Test
    void 나머지_구하기() {
        P120810_나머지구하기 solution = new P120810_나머지구하기();

        assertEquals(1, solution.solution(3, 2));
        assertEquals(0, solution.solution(10, 5));
    }

}