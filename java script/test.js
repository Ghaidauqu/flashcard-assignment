const Card = require("./Card");
const newRecentMistakesFirstSorter = require("./newRecentMistakesFirstSorter");

const cards = [
  new Card("A", true),
  new Card("B", true),
  new Card("C", false),
  new Card("D", false),
];

console.log("Before organizing the card:");
cards.forEach(c => console.log(c.toString()));

const organizer = newRecentMistakesFirstSorter();
const organizedCards = organizer.organize(cards);

console.log("\n \n After organizing the card:");
organizedCards.forEach(c => console.log(c.toString()));