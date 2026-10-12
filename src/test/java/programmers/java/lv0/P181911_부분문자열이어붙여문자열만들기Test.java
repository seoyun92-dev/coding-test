package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181911_부분문자열이어붙여문자열만들기Test {
    @Test
    void 부분_문자열_이어_붙여_문자열_만들기() {
        P181911_부분문자열이어붙여문자열만들기 solution = new P181911_부분문자열이어붙여문자열만들기();

        String[] my_strings = {"progressive", "hamburger", "hammer", "ahocorasick"};
        int[][] parts = {{0, 4}, {1, 2}, {3, 5}, {7, 7}};

        assertEquals("programmers", solution.solution(my_strings, parts));
    }

}