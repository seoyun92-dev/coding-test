package programmers.java.lv0;

public class P181902_문자개수세기 {
    public static int[] solution(String my_string) {
        int[] intArr = new int[52];

        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            int index;
            if (c >= 'a') {
                index = c - 'a' + 26;
            } else {
                index = c - 'A';
            }
            intArr[index]++;
        }
        return intArr;
    }
}
