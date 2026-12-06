function solution1(s) {
  let diff = 0;
  s.toLowerCase()
    .split()
    .forEach((char) => {
      if (char === "p") {
        diff++;
      } else if (char === "y") {
        diff--;
      }
    });
  return diff === 0;
}

function solution(s) {
  let diff = 0;
  for (const char of s.toLowerCase()) {
    if (char === "p") {
      diff++;
    } else if (char === "y") {
      diff--;
    }
  }
  return diff === 0;
}
