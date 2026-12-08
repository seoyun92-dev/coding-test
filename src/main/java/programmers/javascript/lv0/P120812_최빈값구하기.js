function solution(array) {
  const counts = new Map();
  for (const num of array) {
    counts.set(num, (counts.get(num) ?? 0) + 1);
  }
  const max = Math.max(...counts.values());
  const found = [...counts].filter(([, value]) => value === max);
  return found.length > 1 ? -1 : found[0][0];
}
