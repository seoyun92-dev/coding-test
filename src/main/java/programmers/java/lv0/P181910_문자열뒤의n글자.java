package programmers.java.lv0;

public class P181910_문자열뒤의n글자 {
    public String solution(String my_string, int n) {
        return my_string.substring(my_string.length() - n);
    }
}
