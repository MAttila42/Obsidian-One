$val = Get-Random -Minimum 1 -Maximum 101

while ($val % 1 -ne 0) {
	$val = Get-Random -Minimum 1 -Maximum 101
	Write-Host $val
}
Write-Host $val

$count = 0

Write-Host $val

do {
	$guess = Read-Host "Guess the number"
	if ($guess -lt $val) {
		Write-Host "Too low"
	}
	elseif ($guess -gt $val) {
		Write-Host "Too high"
	}
	$count++
} while ($val -ne $guess);

Write-Host "Correct"

switch ($count) {
	(1) { Write-Host "God" }
	(2) { Write-Host "God-Like" }
	(3) { Write-Host "Amazing" }
	(4) { Write-Host "Great" }
	(5) { Write-Host "Good" }
	(6) { Write-Host "Not bad" }
	(7) { Write-Host "Okay" }
	(8) { Write-Host "Meh" }
	(9) { Write-Host "Bad" }
	(10) { Write-Host "Terrible" }
	Default { Write-Host "Shameful" }
}
