<?php

$shop = [
  ["brand" => "Homemade", "type"  => "Dark chocolate", "price" => 2000],
  ["brand" => "Grandma's", "type"  => "Milk chocolate", "price" => 1500],
  ["brand" => "Worldsweet", "type"  => "Milk chocolate", "price" => 3000],
  ["brand" => "Worldsweet", "type"  => "Dark chocolate", "price" => 4000],
  ["brand" => "Worldsweet", "type"  => "Orange essence", "price" => 4000],
  ["brand" => "Homemade", "type"  => "Milk chocolate", "price" => 1000],
  ["brand" => "Speziale", "type"  => "Apple & Cinnamon", "price" => 1000]
];

$brands = [];
$types = [];
foreach ($shop as $item) {
  $brands[] = $item["brand"];
  $types[] = $item["type"];
}
$brands = array_unique($brands);
$types = array_unique($types);

array_multisort($brands);
array_multisort($types);

$min_price = $shop[0]["price"];
$max_price = $shop[0]["price"];
foreach ($shop as $item) {
  $price = $item["price"];
  if ($price < $min_price) {
    $min_price = $price;
  }
  if ($price > $max_price) {
    $max_price = $price;
  }
}

function get_item($shop, $brand, $type)
{
  foreach ($shop as $item) {
    if ($item["brand"] == $brand && $item["type"] == $type) {
      return $item;
    }
  }
  return null;
}

function get_brand_average($shop, $brand)
{
  $sum = 0;
  $count = 0;
  foreach ($shop as $item) {
    if ($item["brand"] == $brand) {
      $sum += $item["price"];
      $count++;
    }
  }
  return round($sum / $count);
}
?>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="index.css">
  <title>Task 1</title>
</head>

<body>
  <h1>Task 1: Candies</h1>
  <table>
    <tbody>
      <tr>
        <th></th>
        <?php foreach ($types as $type): ?>
          <th><?= $type ?></th>
        <?php endforeach; ?>
        <th>Average price</th>
      </tr>
      <?php foreach ($brands as $brand) {
        echo "<tr>";
        echo "<th>" . $brand . "</th>";
        foreach ($types as $type) {
          $item = get_item($shop, $brand, $type);
          $class = "";
          if ($item != null)
            if ($item["price"] == $max_price) {
              $class = "largest";
            } elseif ($item["price"] == $min_price) {
              $class = "lowest";
            }
          echo "<td class=\"" . $class . "\">";
          if ($item != null) {
            echo $item["price"];
          }
          echo "</td>";
        }
        echo "<th>" . get_brand_average($shop, $brand) . "</th>";
        echo "</tr>";
      }
      ?>
    </tbody>
  </table>
</body>

</html>