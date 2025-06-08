import { useEffect, useState } from "react";

export function getRandomIndex(arrayLength) {
  return Math.floor(Math.random() * arrayLength);
}
const DECK = [
  "Cica",
  "Cica",
  "Kutya",
  "Kutya",
  "Béka",
  "Béka",
  "Majom",
  "Majom",
  "Fekete Péter",
];

export function Task1Component() {
  const [index, setIndex] = useState(0);

  function handleClick() {
    setIndex(getRandomIndex(DECK.length));
  }

  useEffect(() => {
    if (DECK[index] === "Fekete Péter") {
      alert("Kihúztad a Fekete Pétert.");
    }
  }, [index])

  return (
    <>
      <h2>Első feladat</h2>
      <div>
        <div>Húzott kártya: {DECK[index]}</div>
        <button onClick={handleClick}>Lap húzás</button>
      </div>
    </>
  );
}
