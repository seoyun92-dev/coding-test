package programmers.java.lv0;

public class P181878_원하는문자열찾기 {
    public int solution(String myString, String pat) {
        return myString.toLowerCase().contains(pat.toLowerCase()) ? 1 : 0;
    }
}
