<?php
require_once "jsonstorage.php";

$error = false;

if ($_SERVER["REQUEST_METHOD"] === "POST") {
  $newCar = (object) [
    "id" => "0",
    "brand" => $_POST["brand"],
    "model" => $_POST["model"],
    "year" => $_POST["year"],
    "transmission" => $_POST["transmission"],
    "fuel_type" => $_POST["fuel_type"],
    "passengers" => $_POST["passengers"],
    "daily_price_huf" => $_POST["daily_price_huf"],
    "image" => $_POST["image"]
  ];

  if (
    empty($_POST["brand"]) ||
    empty($_POST["model"]) ||
    empty($_POST["year"]) ||
    empty($_POST["transmission"]) ||
    empty($_POST["fuel_type"]) ||
    empty($_POST["passengers"]) ||
    empty($_POST["daily_price_huf"]) ||
    empty($_POST["image"]) ||

    !is_numeric($_POST["year"]) ||
    !is_numeric($_POST["passengers"]) ||
    !is_numeric($_POST["daily_price_huf"]) ||

    $_POST["year"] < 1900 ||
    $_POST["year"] > date("Y") ||
    $_POST["passengers"] < 1 ||
    $_POST["daily_price_huf"] < 1 ||

    !filter_var($_POST["image"], FILTER_VALIDATE_URL) ||
    !in_array($_POST["transmission"], ["Manual", "Automatic"]) ||
    !in_array($_POST["fuel_type"], ["Petrol", "Diesel", "Electric"])
  ) {
    $error = true;
  } else {
    $storage = new JsonStorage("./cars.json");
    $storage->insert($newCar);
    header("Location: index.php");
  }
}
?>

<!DOCTYPE html>
<html lang="hu">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Új autó felvétele | iKarRental</title>
  <link rel="stylesheet" href="style.css">
</head>

<body class="bg-background color-foreground font-sans">
  <header>
    <?php require_once "nav.php" ?>
  </header>
  <main class="w-100vw m-auto lg:w-1024px">
    <div class="m-6 text-align-center">
      <h2 class="mb-2xl">Új autó felvétele</h2>
      <form action="" method="post" class="flex flex-col gap-2 color-foreground-variant">
        <input type="text" name="brand" id="brand" placeholder="Márka">
        <input type="text" name="model" id="model" placeholder="Modell">
        <input type="text" name="year" id="year" placeholder="Évjárat">
        <input type="text" name="transmission" id="transmission" placeholder="Váltó">
        <input type="text" name="fuel_type" id="fuel_type" placeholder="Üzemanyag">
        <input type="text" name="passengers" id="passengers" placeholder="Férőhely">
        <input type="text" name="daily_price_huf" id="daily_price_huf" placeholder="Napi bérleti díj">
        <input type="text" name="image" id="image" placeholder="Kép URL">
        <div>
          <button type="submit" class="button">Mentés</button>
        </div>
      </form>
      <?php if ($error): ?>
        <p>Hibás bemenet!</p>
      <?php endif; ?>
    </div>
  </main>
</body>

</html>