package programmers.java.lv0;

public class P181928_이어붙인수 {
    public int solution(int[] num_list) {
        String even = "";
        String odd = "";
        for (int num : num_list) {
            if (num % 2 == 0) {
                even += num;
            } else {
                odd += num;
            }
        }
        return Integer.parseInt(even) + Integer.parseInt(odd);
    }
}
