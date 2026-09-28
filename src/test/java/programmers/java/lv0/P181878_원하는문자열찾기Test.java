package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181878_원하는문자열찾기Test {
    @Test
    void 원하는_문자열_찾기() {
        P181878_원하는문자열찾기 solution = new P181878_원하는문자열찾기();

        assertEquals(1, solution.solution("AbCdEfG", "aBc"));
        assertEquals(0, solution.solution("aaAA", "aaaaa"));
    }
}