class Card {
  constructor(question, answer) {
    this.question = question;
    this.answer = answer; 
  }

  Answer() {
    return this.answer;
  }

  toString() {
    return `Card{Question='${this.question}', Answer=${this.answer}}`;
  }
}

module.exports = Card;