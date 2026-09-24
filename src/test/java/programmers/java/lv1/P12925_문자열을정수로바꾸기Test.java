package programmers.java.lv1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P12925_문자열을정수로바꾸기Test {
    @Test
    void 문자열을_정수로_바꾸기() {
        P12925_문자열을정수로바꾸기 solution = new P12925_문자열을정수로바꾸기();

        assertEquals(1234, solution.solution("1234"));
        assertEquals(-1234, solution.solution("-1234"));
    }

}