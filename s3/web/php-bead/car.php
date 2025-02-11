<?php
require_once "jsonstorage.php";

$storage = new JsonStorage("./cars.json");
$cars = $storage->filter(function ($car) {
  return $car["id"] == $_GET["id"];
});

if (!empty($cars)) {
  $car = reset($cars);
  $fuel = $car["fuel_type"] == "Petrol" ? "Benzin"
    : ($car["fuel_type"] == "Diesel" ? "Dízel" : "Elektromos");
  $transmission = $car["transmission"] == "Manual" ? "Manuális" : "Automata";
}
?>

<!DOCTYPE html>
<html lang="hu">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>
    <?php if (empty($cars)): ?>
      Autó nem található
    <?php else: ?>
      <?= $car["brand"] . " " . $car["model"] ?>
    <?php endif; ?>
    | iKarRental
  </title>
  <link rel="stylesheet" href="style.css">
</head>

<body class="bg-background font-sans color-foreground">
  <header>
    <?php require_once "nav.php" ?>
  </header>
  <main class="w-100vw m-auto lg:w-1024px lg:mt-16">
    <div class="m-6">
      <?php if (empty($cars)): ?>
        <h2 class="text-center">Nincs ilyen autó</h2>
      <?php else: ?>
        <div class="flex flex-col gap-2">
          <div class="flex justify-end text-5xl">
            <span>
              <?= $car["brand"] ?>
              <span class="font-bold"><?= $car["model"] ?></span>
            </span>
          </div>
          <div class="flex flex-col gap-2 lg:flex-row">
            <img src="<?= $car["image"] ?>" class="w-full rounded-2xl">
            <div class="bg-background-variant w-full rounded-2xl">
              <div class="lg:h-full">
                <div class="flex flex-col lt-lg:gap-6 lg:justify-between lg:h-full">
                  <div class="flex flex-col gap-1 p-4 lg:text-xl">
                    <div class="flex flex-row justify-between">
                      <div>
                        Üzemanyag:
                        <span class="font-bold"><?= $fuel ?></span>
                      </div>
                      <div>
                        Gyártási év:
                        <span class="font-bold"><?= $car["year"] ?></span>
                      </div>
                    </div>
                    <div class="flex flex-row justify-between">
                      <div>
                        Váltó:
                        <span class="font-bold"><?= $transmission ?></span>
                      </div>
                      <div>
                        Férőhelyek száma:
                        <span class="font-bold"><?= $car["passengers"] ?></span>
                      </div>
                    </div>
                  </div>
                  <div class="p-4 text-5xl font-bold text-center">
                    <?= $car["daily_price_huf"] . " Ft" ?><span class="text-lg font-thin color-foreground-variant">/nap</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      <?php endif; ?>
    </div>
  </main>
</body>

</html>