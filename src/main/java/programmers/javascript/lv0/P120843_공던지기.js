function solution1(numbers, k) {
  const throwIdx = (k - 1) * 2;
  let newNumbers = [...numbers];
  while (newNumbers.length <= throwIdx) {
    newNumbers = [...newNumbers, ...numbers];
  }
  return newNumbers[throwIdx];
}

function solution(numbers, k) {
  const throwIdx = (k - 1) * 2;
  return numbers[throwIdx % numbers.length];
}

console.log(solution([1, 2, 3, 4], 2)); // 3
console.log(solution([1, 2, 3, 4, 5, 6], 5)); // 3
console.log(solution([1, 2, 3], 3)); // 2
console.log(solution([1, 2, 3, 4], 3)); // 1이 나와야 해

// k -> 2: 0,2 => (n-1) * 2
// k -> 5: 0,2,4,6,8 => (n-1) * 2
// k -> 3: 0,2,4 => (n-1) * 2
