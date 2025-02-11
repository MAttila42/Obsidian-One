<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Document</title>
</head>

<body>
  <select>
    <?php
    $arr = array(
      1 => "Horror",
      2 => "Kaland",
      3 => "Akció",
      4 => "Vígjáték",
    );
    foreach ($arr as $key => $value) {
      echo "<option value=\"$key\">$value</option>";
    }
    ?>
  </select>
</body>

</html>