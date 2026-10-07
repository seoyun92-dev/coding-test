package programmers.java.lv1;

public class P12948_핸드폰번호가리기 {
    public String solution(String phone_number) {
        int lastPos = phone_number.length() - 4;
        return "*".repeat(lastPos) + phone_number.substring(lastPos);
    }
}
