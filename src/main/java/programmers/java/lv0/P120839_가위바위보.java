package programmers.java.lv0;

public class P120839_가위바위보 {
    public String solution(String rsp) {
        StringBuilder sb = new StringBuilder();
        char[] rspCharArray = rsp.toCharArray();
        for (char c : rspCharArray) {
            if (c == '2') {
                sb.append('0');
            } else if (c == '0') {
                sb.append('5');
            } else {
                sb.append('2');
            }
        }
        return sb.toString();
    }
}
