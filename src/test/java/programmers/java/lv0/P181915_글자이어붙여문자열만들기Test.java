package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181915_글자이어붙여문자열만들기Test {
    @Test
    void 글자_이어_붙여_문자열_만들기 () {
        P181915_글자이어붙여문자열만들기 solution = new P181915_글자이어붙여문자열만들기();

        int[] index_list = new int[]{16, 6, 5, 3, 12, 14, 11, 11, 17, 12, 7};
        int[] index_list2 = new int[]{1, 2, 0, 0, 3};

        assertEquals("programmers", solution.solution("cvsgiorszzzmrpaqpe", index_list));
        assertEquals("pizza", solution.solution("zpiaz", index_list2));
    }

    @Test
    void 글자_이어_붙여_문자열_만들기2 () {
        P181915_글자이어붙여문자열만들기 solution = new P181915_글자이어붙여문자열만들기();

        int[] index_list = new int[]{16, 6, 5, 3, 12, 14, 11, 11, 17, 12, 7};
        int[] index_list2 = new int[]{1, 2, 0, 0, 3};

        assertEquals("programmers", solution.solution2("cvsgiorszzzmrpaqpe", index_list));
        assertEquals("pizza", solution.solution2("zpiaz", index_list2));
    }
}