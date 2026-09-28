package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181863_rny_stringTest {
    @Test
    void rny_string() {
        P181863_rny_string solution = new P181863_rny_string();

        String actual1 = "masterpiece";
        String expected1 = "rnasterpiece";

        String actual2 = "programmers";
        String expected2 = "prograrnrners";

        String actual3 = "jerry";
        String expected3 = "jerry";

        String actual4 = "burn";
        String expected4 = "burn";

        assertEquals(expected1, solution.solution(actual1));
        assertEquals(expected2, solution.solution(actual2));
        assertEquals(expected3, solution.solution(actual3));
        assertEquals(expected4, solution.solution(actual4));
    }

}