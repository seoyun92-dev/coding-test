function solution1(answers) {
  const p1 = [1, 2, 3, 4, 5];
  const p2 = [2, 1, 2, 3, 2, 4, 2, 5];
  const p3 = [3, 3, 1, 1, 2, 2, 4, 4, 5, 5];

  const count = [0, 0, 0];
  let answer = [];
  answers.forEach((num, idx) => {
    if (num === p1[idx % p1.length]) count[0]++;
    if (num === p2[idx % p2.length]) count[1]++;
    if (num === p3[idx % p3.length]) count[2]++;
  });
  const max = Math.max(...count);
  count.forEach((score, idx) => {
    if (score === max) answer.push(idx + 1);
  });
  return answer;
}

function solution(answers) {
  // answers = [1, 3, 2, 4, 2]
  const patterns = [
    [1, 2, 3, 4, 5],
    [2, 1, 2, 3, 2, 4, 2, 5],
    [3, 3, 1, 1, 2, 2, 4, 4, 5, 5],
  ];

  const scores = patterns.map(
    (pattern) =>
      answers.filter((num, idx) => num === pattern[idx % pattern.length])
        .length,
  );
  // 1번 수포자 (pattern = [1, 2, 3, 4, 5])
  //   idx 0: 1 === pattern[0 % 5] = 1  ✔
  //   idx 1: 3 === pattern[1 % 5] = 2  ✘
  //   idx 2: 2 === pattern[2 % 5] = 3  ✘
  //   idx 3: 4 === pattern[3 % 5] = 4  ✔
  //   idx 4: 2 === pattern[4 % 5] = 5  ✘
  //   → filter 결과 [1, 4], length = 2
  // 2번 수포자 → 2번 맞힘 (idx 2, 4)
  // 3번 수포자 → 2번 맞힘 (idx 1, 4)
  // scores = [2, 2, 2]

  const max = Math.max(...scores); // max = 2

  return scores
    .map((score, idx) => (score === max ? idx + 1 : 0)) // [1, 2, 3]
    .filter((person) => person !== 0); // 0이 없으니 [1, 2, 3]
}

console.log(solution([1, 2, 3, 4, 5])); // [1]
console.log(solution([1, 3, 2, 4, 2])); // [1,2,3]
