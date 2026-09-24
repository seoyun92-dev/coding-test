package programmers.java.lv1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P12928_약수의합Test {
    @Test
    void 약수의_합() {
        P12928_약수의합 solution = new P12928_약수의합();

        assertEquals(28, solution.solution(12)); // 1, 2, 3, 4, 6, 12
        assertEquals(6, solution.solution(5)); // 1, 5
        assertEquals(7, solution.solution(4)); // 1, 2, 4
    }

}