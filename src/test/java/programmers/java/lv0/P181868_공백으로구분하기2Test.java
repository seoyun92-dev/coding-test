package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181868_공백으로구분하기2Test {
    @Test
    void 공백으로_구분하기_2() {
        P181868_공백으로구분하기2 solution = new P181868_공백으로구분하기2();

        String[] expected = {"i", "love", "you"};
        String my_string = "i    love  you";

        assertArrayEquals(expected, solution.solution(my_string));
    }

}