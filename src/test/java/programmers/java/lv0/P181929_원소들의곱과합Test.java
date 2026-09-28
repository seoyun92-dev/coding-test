package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181929_원소들의곱과합Test {

    @Test
    void 원소들의_곱과_합() {
        P181929_원소들의곱과합 solution = new P181929_원소들의곱과합();
        int[] actual = {3, 4, 5, 2, 1};
        int[] actual2 = {5, 7, 8, 3};

        assertEquals(1, solution.solution(actual));
        assertEquals(0, solution.solution(actual2));
    }
}