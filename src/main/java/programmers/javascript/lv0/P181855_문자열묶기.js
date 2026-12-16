function solution(strArr) {
  const countMap = new Map();
  for (const str of strArr) {
    countMap.set(str.length, (countMap.get(str.length) ?? 0) + 1);
  }
  return Math.max(...countMap.values());
}

console.log(solution(["a", "bc", "d", "efg", "hi"])); // 2
