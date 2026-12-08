const numbersArr = [
  "zero",
  "one",
  "two",
  "three",
  "four",
  "five",
  "six",
  "seven",
  "eight",
  "nine",
];

function solution(numbers) {
  numbersArr.forEach((strNum, idx) => {
    numbers = numbers.replaceAll(strNum, idx);
  });
  return Number(numbers);
}
