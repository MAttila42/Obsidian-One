<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Document</title>
</head>

<body>
  <?php
  class Question
  {
    public $text;
    public $answers;
    public $correct;

    public function __construct(string $text, array $answers, int $correct)
    {
      $this->text = $text;
      $this->answers = $answers;
      $this->correct = $correct;
    }
  }

  $arr = array(
    new Question("Milyen évet írunk?", ["2012", "2020", "2024"], 2),
    new Question("Milyen színű az ég?", ["Piros", "Kék", "Zöld"], 1),
  );
  $id = 0;

  for ($i = 0; $i < count($arr); $i++) {
    $q = $arr[$i];
    echo "<h2>$q->text</h2>";
    for ($j = 0; $j < count($q->answers); $j++) {
      echo "\n<input type=\"radio\" id=\"$id\" name=\"$i\">";
      echo "<label for=\"$id\">" . $q->answers[$j] . "</label><br>";
      $id++;
    }
  }
  ?>
</body>

</html>