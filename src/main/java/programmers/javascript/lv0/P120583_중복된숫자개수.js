function solution(array, n) {
  let count = 0;
  for (const num of array) {
    if (num === n) count++;
  }
  return count;
}

console.log(solution([1, 1, 2, 3, 4, 5], 1)); // 2
console.log(solution([0, 2, 3, 4], 1)); // 0
