package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181849_문자열정수의합Test {
    @Test
    void 문자열_정수의_합() {
        P181849_문자열정수의합 solution = new P181849_문자열정수의합();

        assertEquals(45, solution.solution("123456789"));
        assertEquals(1, solution.solution("1000000"));
    }

    @Test
    void 문자열_정수의_합2() {
        P181849_문자열정수의합 solution = new P181849_문자열정수의합();

        assertEquals(45, solution.solution2("123456789"));
        assertEquals(1, solution.solution2("1000000"));
    }
}