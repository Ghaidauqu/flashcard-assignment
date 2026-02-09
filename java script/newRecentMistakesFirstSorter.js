function newRecentMistakesFirstSorter() {
  return {
    organize(cards) {
      const organized = [];

      for (const c of cards) {
        if (!c.Answer()) {
          organized.push(c);
        }
      }

      for (const c of cards) {
        if (c.Answer()) {
          organized.push(c);
        }
      }

      return organized;
    }
  };
}

module.exports = newRecentMistakesFirstSorter;