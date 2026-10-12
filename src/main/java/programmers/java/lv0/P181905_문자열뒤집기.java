package programmers.java.lv0;

public class P181905_문자열뒤집기 {
    public String solution(String my_string, int s, int e) {
        String oldString = my_string.substring(s, e+1);
        String newString = new StringBuilder(oldString).reverse().toString();
        return my_string.substring(0, s) + newString + my_string.substring(e + 1);
    }
}
