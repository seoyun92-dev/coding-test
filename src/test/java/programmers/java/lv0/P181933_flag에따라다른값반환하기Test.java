package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181933_flag에따라다른값반환하기Test {
    @Test
    void flag에_따라_다른_값_반환하기() {
        P181933_flag에따라다른값반환하기 solution = new P181933_flag에따라다른값반환하기();

        assertEquals(3, solution.solution(-4,7,true));
        assertEquals(-11, solution.solution(-4,7,false));
    }

}