function solution(order) {
  return String(order)
    .split("")
    .filter((str) => str === "3" || str === "6" || str === "9").length;
}

console.log(solution(3)); // 1
console.log(solution(29423)); // 2
