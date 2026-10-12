package programmers.java.lv0;

public class P181872_특정문자열로끝나는가장긴부분문자열찾기 {
    public String solution(String myString, String pat) {
        int toIndex = myString.lastIndexOf(pat) + pat.length();
        return myString.substring(0, toIndex);
    }
}
