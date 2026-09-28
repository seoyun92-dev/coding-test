package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181850_정수부분Test {
    @Test
    void 정수_부분() {
        P181850_정수부분 solution = new P181850_정수부분();

        assertEquals(1, solution.solution(1.42));
        assertEquals(69, solution.solution(69.32));
    }

}