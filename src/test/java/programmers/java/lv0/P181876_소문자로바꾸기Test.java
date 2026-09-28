package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181876_소문자로바꾸기Test {
    @Test
    void 소문자로_바꾸기() {
        P181876_소문자로바꾸기 solution = new P181876_소문자로바꾸기();

        assertEquals("abcdefg", solution.solution("aBcDeFg"));
        assertEquals("aaa", solution.solution("aaa"));
    }

}