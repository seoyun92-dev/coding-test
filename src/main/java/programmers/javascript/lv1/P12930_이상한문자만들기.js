function solution(s) {
  return s
    .split(" ")
    .map((word) => {
      let newWord = "";
      for (let i = 0; i < word.length; i++) {
        newWord += i % 2 === 0 ? word[i].toUpperCase() : word[i].toLowerCase();
      }
      return newWord;
    })
    .join(" ");
}

console.log(solution("try hello world"));
