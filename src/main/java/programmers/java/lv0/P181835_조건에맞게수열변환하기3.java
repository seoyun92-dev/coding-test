package programmers.java.lv0;

import java.util.Arrays;

public class P181835_조건에맞게수열변환하기3 {
    public int[] solution(int[] arr, int k) {
        return k % 2 == 0 ? Arrays.stream(arr).map(num -> num + k).toArray() : Arrays.stream(arr).map(num -> num * k).toArray();
    }
}
