package programmers.java.lv0;

import java.util.Arrays;

public class P181927_마지막두원소 {
    public int[] solution(int[] num_list) {
        int lastNum = num_list[num_list.length - 1];
        int lastBeforeNum = num_list[num_list.length - 2];
        int[] answer = Arrays.copyOf(num_list, num_list.length + 1);
        if (lastNum > lastBeforeNum) {
            answer[num_list.length] = lastNum - lastBeforeNum;
        } else {
            answer[num_list.length] = lastNum * 2;
        }
        return answer;
    }
}
