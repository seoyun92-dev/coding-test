package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P120820_나이출력Test {
    @Test
    void 나이_출력() {
        P120820_나이출력 solution = new P120820_나이출력();

        assertEquals(1983, solution.solution(40));
        assertEquals(2000, solution.solution(23));
    }

}