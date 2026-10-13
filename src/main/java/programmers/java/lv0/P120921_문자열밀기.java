package programmers.java.lv0;

public class P120921_문자열밀기 {
    public int solution(String A, String B) {
        int length = A.length();
        int index = (A + A).lastIndexOf(B);
        if (index == -1) {
            return -1;
        }
        return (length - index) % length;
    }
}
