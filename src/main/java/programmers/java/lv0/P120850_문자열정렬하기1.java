package programmers.java.lv0;

public class P120850_문자열정렬하기1 {
    public int[] solution(String my_string) {
        return my_string.chars()
                .filter(Character::isDigit)
                .map(c -> c - '0')
                .sorted()
                .toArray();
    }
}
