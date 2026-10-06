package programmers.java.lv0;

public class P120837_개미군단 {
    public int solution(int hp) {
        int count = hp / 5;
        hp %= 5;
        count += hp / 3;
        hp %= 3;
        count += hp;
        return count;
    }
}
