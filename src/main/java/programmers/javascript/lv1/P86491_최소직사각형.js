function solution(sizes) {
  let maxW = 0;
  let maxH = 0;
  for (const size of sizes) {
    const w = Math.max(...size);
    const h = Math.min(...size);

    maxW = Math.max(w, maxW);
    maxH = Math.max(h, maxH);
  }
  return maxW * maxH;
}

console.log(
  solution([
    [60, 50],
    [30, 70],
    [60, 30],
    [80, 40],
  ]),
); // 4000
console.log(
  solution([
    [10, 7],
    [12, 3],
    [8, 15],
    [14, 7],
    [5, 15],
  ]),
); // 120
console.log(
  solution([
    [14, 4],
    [19, 6],
    [6, 16],
    [18, 7],
    [7, 11],
  ]),
); // 133
