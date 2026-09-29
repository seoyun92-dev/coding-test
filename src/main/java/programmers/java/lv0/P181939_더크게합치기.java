package programmers.java.lv0;

public class P181939_더크게합치기 {
    public int solution(int a, int b) {
        String strA = String.valueOf(a);
        String strB = String.valueOf(b);

        int aConcatB = Integer.parseInt(strA.concat(strB));
        int bConcatA = Integer.parseInt(strB.concat(strA));

        return Math.max(aConcatB, bConcatA);
    }
}
