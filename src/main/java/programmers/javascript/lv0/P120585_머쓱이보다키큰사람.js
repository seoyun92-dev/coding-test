function solution1(array, height) {
  let answer = 0;
  for (const h of array) {
    if (h > height) answer++;
  }
  return answer;
}

function solution(array, height) {
  return array.filter((h) => h > height).length;
}
