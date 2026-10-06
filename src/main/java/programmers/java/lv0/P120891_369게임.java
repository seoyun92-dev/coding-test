package programmers.java.lv0;

public class P120891_369게임 {
    public int solution(int order) {
        int count = 0;
        while (order > 0) {
            int rem = order % 10;
            if (rem == 3 || rem == 6 || rem == 9) {
                count++;
            }
            order /= 10;
        }
        return count;
    }
}
