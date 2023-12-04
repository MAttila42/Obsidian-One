$list = @()

for ($j = 1; $j -le 6; $j++) {
	$score = 10
	foreach ($item in (Get-Process | Sort-Object -Property CPU -Descending | Select-Object -Property Id, Name -First 10)) {
		$i = 0
		while (($i -lt $list.Length) -and ($list[$i].id -ne $item.Id)) {
			$i++
		}
		if ($i -ge $list.Length) {
			$list += @{
				id    = $item.Id
				name  = $item.Name
				score = 0
			}
		}
		else {
			$list[$i].score += $score
		}
		$score--
	}
	Start-Sleep 10
}

$list | Sort-Object -Property score -Descending | Select-Object -First 3
