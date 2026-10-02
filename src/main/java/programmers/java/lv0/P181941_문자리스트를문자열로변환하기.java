package programmers.java.lv0;

public class P181941_문자리스트를문자열로변환하기 {
    public String solution(String[] arr) {
        StringBuilder sb = new StringBuilder();
        for (String str : arr) {
            sb.append(str);
        }
        return sb.toString();
    }
}
