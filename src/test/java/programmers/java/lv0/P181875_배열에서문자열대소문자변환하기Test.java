package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181875_배열에서문자열대소문자변환하기Test {
    @Test
    void 배열에서_문자열_대소문자_변환하기() {
        P181875_배열에서문자열대소문자변환하기 solution = new P181875_배열에서문자열대소문자변환하기();

        String[] expected = {"aaa", "BBB", "ccc", "DDD"};
        String[] strArr = {"AAA","BBB","CCC","DDD"};

        String[] expected2 = {"abc","ABC"};
        String[] strArr2 = {"aBc","AbC"};

        assertArrayEquals(expected, solution.solution(strArr));
        assertArrayEquals(expected2, solution.solution(strArr2));
    }

}