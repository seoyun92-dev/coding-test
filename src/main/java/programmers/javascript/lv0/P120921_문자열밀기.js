function solution1(A, B) {
  for (let i = 0; i < A.length; i++) {
    if (A === B) return 0;
    A = A[A.length - 1] + A.slice(0, A.length - 1);
    if (A === B) return i + 1;
  }
  return -1;
}

function solution(A, B) {
  return (B + B).indexOf(A);
}

console.log(solution("hello", "ohell")); // 1
console.log(solution("apple", "elppa")); // -1
console.log(solution("atat", "tata")); // 1
console.log(solution("abc", "abc")); // 0
