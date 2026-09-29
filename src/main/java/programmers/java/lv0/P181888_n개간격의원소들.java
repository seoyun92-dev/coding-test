package programmers.java.lv0;

public class P181888_n개간격의원소들 {
    public int[] solution(int[] num_list, int n) {
        int size = ((num_list.length - 1) / n) + 1;
        int[] answer = new int[size];
        int index = 0;
        for (int i = 0; i < num_list.length; i = i + n) {
            answer[index] = num_list[i];
            index++;
        }
        return answer;
    }
}
