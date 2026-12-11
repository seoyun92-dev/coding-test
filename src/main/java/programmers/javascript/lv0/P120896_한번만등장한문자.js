function solution(s) {
  return s
    .split("")
    .filter((ch) => s.indexOf(ch) === s.lastIndexOf(ch))
    .sort()
    .join("");
}

console.log(solution("abcabcadc")); // "d"
console.log(solution("abdc")); // "abcd"
console.log(solution("hello")); // "eho"
