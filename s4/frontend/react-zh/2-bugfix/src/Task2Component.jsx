import { useEffect, useState } from "react";

export function Task2Component() {
  const [imgCount, setImgCount] = useState(0);
  const [imgArray, setImgArray] = useState([]);

  useEffect(() => {
    const fetchImage = async () => {
      try {
        const response = await fetch(`https://randomuser.me/api/`);
        const data = await response.json();
        if (imgArray.length < imgCount) {
          setImgArray([...imgArray, data.results[0].picture.large]);
        }
      } catch (error) {
        console.error("Error fetching image:", error);
      }
    };

    fetchImage();
  }, [imgCount, imgArray]);

  const handleIncrement = () => {
    setImgCount(imgCount + 1);
  };

  return (
    <div>
      <h2>Második feladat</h2>
      <div>
        {imgArray.map((img) => (
          <img src={img} alt="Random image" />
        ))}
      </div>
      <div>
        <p>Képek száma: {imgCount}</p>
        <button onClick={handleIncrement}>Növelés</button>
      </div>
    </div>
  );
}
