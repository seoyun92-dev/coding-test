package programmers.java.lv0;

public class P181915_글자이어붙여문자열만들기 {
    public String solution(String my_string, int[] index_list) {
        String answer = "";
        for (int i = 0; i < index_list.length; i++) {
            answer += my_string.charAt(index_list[i]);
        }
        return answer;
    }

    public String solution2(String my_string, int[] index_list) {
        StringBuilder answer = new StringBuilder();
        for (int i = 0; i < index_list.length; i++) {
            answer.append(my_string.charAt(index_list[i]));
        }
        return answer.toString();
    }
}
