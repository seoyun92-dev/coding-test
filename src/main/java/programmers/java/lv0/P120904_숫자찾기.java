package programmers.java.lv0;

public class P120904_숫자찾기 {
    public int solution(int num, int k) {
        char[] numToCharArr = String.valueOf(num).toCharArray();

        for (int i = 0; i < numToCharArr.length; i++) {
            int strToNum = numToCharArr[i] - '0';

            if (strToNum == k) {
                return i + 1;
            }
        }
        return -1;
    }
}
