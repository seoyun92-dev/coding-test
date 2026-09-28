package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181845_문자열로변환Test {
    @Test
    void 문자열로_변환() {
        P181845_문자열로변환 solution = new P181845_문자열로변환();

        assertEquals("123", solution.solution(123));
        assertEquals("2573", solution.solution(2573));

    }
}