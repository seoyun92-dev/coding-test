package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181907_문자열앞의n글자Test {
    @Test
    void 문자열_앞의_n글자() {
        P181907_문자열앞의n글자 solution = new P181907_문자열앞의n글자();

        assertEquals("ProgrammerS", solution.solution("ProgrammerS123",11));
        assertEquals("He110", solution.solution("He110W0r1d",5));
    }
}