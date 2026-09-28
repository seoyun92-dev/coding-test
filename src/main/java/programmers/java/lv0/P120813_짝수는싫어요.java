package programmers.java.lv0;

public class P120813_짝수는싫어요 {
    public int[] solution(int n) {
        // 홀수나 짝수로 이루어진 배열 사이즈: (n + 1) / 2
        int size = (n + 1) / 2;
        int[] answer = new int[size];

        for (int i = 1; i <= n ; i=i+2) {
            answer[(i - 1) / 2] = i; // 인덱스는 (i - 1) / 2 => 0, 1, 2, 3
        }
        return answer;
    }
}
