package programmers.java.lv0;

public class P181871_문자열이몇번등장하는지세기 {
    public int solution(String myString, String pat) {
        int fromIndex = 0;
        int count = 0;
        while (true) {
            int index = myString.indexOf(pat, fromIndex);
            if (index == -1) {
                break;
            }

            count++;
            fromIndex = index + 1;
        }
        return count;
    }
}
