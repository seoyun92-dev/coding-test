package programmers.java.lv1;

public class P87389_나머지가1이되는수찾기 {
    public int solution(int n) {
        for (int i = 2; i < n; i++) {
            if ((n - 1) % i == 0) {
                return i;
            }
        }
        return -1;
    }
}
