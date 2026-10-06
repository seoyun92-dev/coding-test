package programmers.java.lv0;

public class P120845_주사위의개수 {
    public int solution(int[] box, int n) {
        int answer = 1;
        for (int length : box) {
            answer *= length / n;
        }
        return answer;
    }
}
