function solution(array, commands) {
  return commands.map((command) => {
    const [start, end, order] = command;
    const sortedSlicedArr = array.slice(start - 1, end).sort((a, b) => a - b);
    return sortedSlicedArr[order - 1];
  });
}
