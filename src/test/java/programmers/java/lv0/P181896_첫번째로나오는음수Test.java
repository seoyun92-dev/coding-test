package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181896_첫번째로나오는음수Test {
    @Test
    void 첫_번째로_나오는_음수() {
        P181896_첫번째로나오는음수 solution = new P181896_첫번째로나오는음수();

        int[] num_list = {12, 4, 15, 46, 38, -2, 15};
        int[] num_list2 = {13, 22, 53, 24, 15, 6};

        assertEquals(5, solution.solution(num_list));
        assertEquals(-1, solution.solution(num_list2));
    }
}