function solution(clothes) {
  const counts = new Map();

  for (const [, type] of clothes) {
    counts.set(type, (counts.get(type) ?? 0) + 1);
  }

  let multiply = 1;
  for (const count of counts.values()) {
    multiply *= count + 1; // +1 = 그 종류를 안 입는 선택
  }

  return multiply - 1; // -1 = 전부 안 입는 경우
}
