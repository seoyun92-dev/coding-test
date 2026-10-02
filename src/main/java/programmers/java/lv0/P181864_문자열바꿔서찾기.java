package programmers.java.lv0;

public class P181864_문자열바꿔서찾기 {
    public int solution(String myString, String pat) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < myString.length(); i++) {
            if (myString.charAt(i) == 'A') {
                sb.append('B');
            } else {
                sb.append('A');
            }
        }
        return sb.toString().contains(pat) ? 1 : 0;
    }
}
