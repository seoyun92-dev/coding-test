package programmers.java.lv0;

import java.util.Arrays;

public class P181861_배열의원소만큼추가하기 {
    public int[] solution(int[] arr) {
        int size = Arrays.stream(arr).sum();
        int[] answer = new int[size];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i]; j++) {
                answer[index] = arr[i];
                index++;
            }
        }
        return answer;
    }
}
