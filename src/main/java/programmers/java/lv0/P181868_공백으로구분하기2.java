package programmers.java.lv0;

public class P181868_공백으로구분하기2 {
    public String[] solution(String my_string) {
        return my_string.trim().split("\\s+");
    }
}
