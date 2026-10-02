package programmers.java.lv0;

public class P120583_중복된숫자개수 {
    public int solution(int[] array, int n) {
        int count = 0;
        for (int num : array) {
            if (num == n) count++;
        }
        return count;
    }
}
