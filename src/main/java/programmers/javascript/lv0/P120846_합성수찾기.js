function solution(n) {
  let result = 0;
  for (let i = 1; i <= n; i++) {
    if (isComposite(i)) result++;
  }
  return result;
}

function isComposite(num) {
  let cnt = 0;
  for (let i = 1; i <= num; i++) {
    if (num % i === 0) cnt++;
  }
  return cnt >= 3;
}

console.log(solution(10)); // 5 => 4,6,8,9,10
console.log(solution(15)); // 8 => 4, 6, 8, 9, 10, 12, 14, 15
