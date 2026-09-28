package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181842_부분문자열Test {
    @Test
    void 부분_문자열() {
        P181842_부분문자열 solution = new P181842_부분문자열();

        assertEquals(1, solution.solution("abc","aabcc"));
        assertEquals(0, solution.solution("tbt","tbbttb"));
    }

}