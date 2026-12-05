function solution1(participant, completion) {
  participant.sort();
  completion.sort();
  for (let i = 0; i < participant.length; i++) {
    if (participant[i] !== completion[i]) return participant[i];
  }
}

function solution2(participant, completion) {
  const completionList = {};
  completion.forEach(
    (person) => (completionList[person] = (completionList[person] ?? 0) + 1),
  );
  for (const name of participant) {
    if (!completionList[name]) return name;
    completionList[name] -= 1;
  }
}

function solution(participant, completion) {
  const counts = new Map();

  for (const name of participant) {
    counts.set(name, (counts.get(name) ?? 0) + 1);
  }

  for (const name of completion) {
    counts.set(name, counts.get(name) - 1);
  }

  for (const [name, count] of counts) {
    if (count > 0) return name;
  }
}
