package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181910_문자열뒤의n글자Test {
    @Test
    void 문자열_뒤의_n글자() {
        P181910_문자열뒤의n글자 solution = new P181910_문자열뒤의n글자();

        assertEquals("grammerS123", solution.solution("ProgrammerS123", 11));
        assertEquals("W0r1d", solution.solution("He110W0r1d", 5));
    }

}