package programmers.java.lv0;

public class P181920_카운트업 {
    public int[] solution(int start_num, int end_num) {
        int size = end_num - start_num + 1;
        int[] answer = new int[size];
        int index = 0;
        for (int i = start_num; i <= end_num ; i++) {
            answer[index] = i;
            index++;
        }
        return answer;
    }

    public int[] solution2(int start_num, int end_num) {
        int size = end_num - start_num + 1;
        int[] answer = new int[size];
        for (int i = start_num; i <= end_num ; i++) {
            answer[i - start_num] = i; // i - start_num 을 통해 인덱스가 0부터 시작하도록!
        }
        return answer;
    }
}
