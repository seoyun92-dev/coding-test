package programmers.java.lv1;

public class P12947_하샤드수 {
    public boolean solution(int x) {
        int sum = 0;
        int copied = x;
        while (copied > 0) {
            sum += copied % 10;
            copied /= 10;
        }
        return x % sum == 0;
    }

    public boolean solution2(int x) {
        int sum = String.valueOf(x)
                .chars()
                .map(c -> c - '0')
                .sum();

        return x % sum == 0;
    }
}
