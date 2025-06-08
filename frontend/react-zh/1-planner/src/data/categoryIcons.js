const categoryIcons = {
  "Fókusz idő": "⏱️",
  Hobbi: "🎨",
  Szabadidő: "🎮",
  Sport: "🏃‍♂️",
};
export const getIcon = (category) => {
  return categoryIcons[category]
}

export default categoryIcons;
