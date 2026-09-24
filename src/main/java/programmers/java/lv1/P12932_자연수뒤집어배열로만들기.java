package programmers.java.lv1;

import java.util.ArrayList;
import java.util.List;

public class P12932_자연수뒤집어배열로만들기 {
    /**
     * 첫 번째 풀이:
     * - n % 10으로 마지막 자릿수를 구해 List에 순서대로 저장한다.
     * - n / 10으로 마지막 자릿수를 제거하며 n이 0이 될 때까지 반복한다.
     * - List<Integer>를 Stream을 이용해 int[]로 변환한다.
     *
     * 개선점:
     * - 결과가 int[]로 필요한데 중간에 List<Integer>를 생성하고 다시 배열로 변환하는 과정이 필요하다.
     * - 자릿수를 먼저 구하면 List 없이 int[]에 직접 값을 저장할 수 있다.
     */
    public int[] solution(long n) {
        List<Integer> list = new ArrayList<>();
        while (n > 0) {
            list.add((int) (n % 10));
            n /= 10;
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * 개선 풀이:
     * - n을 10으로 나누며 자릿수를 구해 int[] 크기를 결정한다.
     * - n % 10으로 마지막 자릿수를 추출해 배열에 순서대로 저장한다.
     * - 원본 n을 보존하기 위해 자릿수 계산에는 temp를 사용한다.
     *
     * 시간복잡도: O(d), d는 n의 자릿수
     */
    public int[] solution2(long n) {
        // 배열 사이즈 구하기
        int length = 0;
        long temp = n;
        while (temp > 0) {
            temp /= 10;
            length++;
        }
        int[] answer = new int[length];

        // 배열에 값 추가하기 => 인덱스 사용
        int index = 0;

        while (n > 0) {
            answer[index] = (int) (n % 10);
            n /= 10;
            index++;
        }
        return answer;
    }
}
