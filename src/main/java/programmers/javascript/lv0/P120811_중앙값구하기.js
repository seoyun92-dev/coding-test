function solution(array) {
  const idx = (array.length - 1) / 2;
  array.sort((a, b) => a - b);
  return array[idx];
}

console.log(solution([1, 2, 7, 10, 11])); // 7
console.log(solution([9, -1, 0])); // 0
