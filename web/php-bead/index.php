<?php
require_once "jsonstorage.php";

$storage = new JsonStorage("./cars.json");
$cars = $storage->all();
$min_price = min(array_column($cars, "daily_price_huf"));
$max_price = max(array_column($cars, "daily_price_huf"));

if ($_SERVER["REQUEST_METHOD"] == "POST") {
  $passengers = $_POST["passengers"];
  if ($passengers == "") {
    $passengers = "0";
  }
  $transmission = $_POST["transmission"];
  if ($transmission == "") {
    $transmission = "all";
  }
  $price_min = $_POST["price_min"];
  if ($price_min == "") {
    $price_min = $min_price;
  }
  $price_max = $_POST["price_max"];
  if ($price_max == "") {
    $price_max = $max_price;
  }
  $cars = $storage->filter(function ($car) use ($passengers, $transmission, $price_min, $price_max) {
    return $car["passengers"] >= $passengers
      && ($transmission == "all" || $car["transmission"] == $transmission)
      && $car["daily_price_huf"] >= $price_min
      && $car["daily_price_huf"] <= $price_max;
  });
}
?>

<!DOCTYPE html>
<html lang="hu">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Főoldal | iKarRental</title>
  <link rel="stylesheet" href="style.css">
</head>

<body class="bg-background font-sans color-foreground">
  <header>
    <?php require_once "nav.php" ?>
  </header>
  <main class="w-100vw m-auto lg:w-1024px">
    <div class="m-6">
      <h2 class="mb-2xl">Kölcsönözz autókat könnyedén!</h2>
      <div class="flex flex-wrap gap-6 lg:justify-center">
        <form action="" method="post" class="flex flex-col gap-2 color-foreground-variant w-full">
          <div>
            <input type="number" name="passengers" id="passengers" placeholder="0">
            <label for="passengers">férőhely</label>
            <select name="transmission" id="transmission">
              <option value="all" selected>Váltó típusa</option>
              <option value="Manual">Manuális</option>
              <option value="Automatic">Automata</option>
            </select>
          </div>
          <div>
            <input type="number" name="price_min" id="price_min" placeholder="<?= $min_price ?>">
            -
            <input type="number" name="price_max" id="price_max" placeholder="<?= $max_price ?>">
            Ft
          </div>
          <div><button type="submit" class="button">Szűrés</button></div>
        </form>
        <?php foreach ($cars as $car): ?>
          <a href="/car.php?id=<?= $car["id"] ?>" class="flex flex-col bg-secondary rounded-xl transition-300 hover:bg-secondary-variant hover:transition-100  hover:filter-grayscale-50 lg:w-76">
            <img src="<?= $car["image"] ?>" class="w-full rounded-t-xl">
            <div class="flex flex-row justify-between p-4 lg:flex-col">
              <div>
                <div class="text-2xl">
                  <span class="text-xl"><?= $car["brand"] ?></span>
                  <span class="font-bold"><?= $car["model"] ?></span>
                </div>
                <div class="text-lg color-foreground-variant">
                  <span><?= $car["passengers"] . " férőhely - " ?></span>
                  <?php if ($car["transmission"] == "Manual"): ?>
                    <span>Manuális</span>
                  <?php else: ?>
                    <span>Automata</span>
                  <?php endif; ?>
                </div>
              </div>
              <div class="flex justify-end mt-3">
                <span class="button-disabled text-xl font-bold"><?= $car["daily_price_huf"] . " Ft/nap" ?></span>
              </div>
            </div>
          </a>
        <?php endforeach; ?>
      </div>
    </div>
  </main>
</body>

</html>