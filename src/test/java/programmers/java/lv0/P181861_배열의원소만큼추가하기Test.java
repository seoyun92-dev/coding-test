package programmers.java.lv0;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class P181861_배열의원소만큼추가하기Test {
    @Test
    void 배열의_원소만큼_추가하기() {
        P181861_배열의원소만큼추가하기 solution = new P181861_배열의원소만큼추가하기();


        int[] expected = {5, 5, 5, 5, 5, 1, 4, 4, 4, 4};
        int[] arr = {5, 1, 4};

        int[] expected2 = {6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6};
        int[] arr2 = {6, 6};

        int[] expected3 = {1};
        int[] arr3 = {1};

        assertArrayEquals(expected, solution.solution(arr));
        assertArrayEquals(expected2, solution.solution(arr2));
        assertArrayEquals(expected3, solution.solution(arr3));
    }
}