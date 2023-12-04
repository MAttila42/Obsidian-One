param($n)

if ($n -lt 1 -or $n -gt 9) {
	Write-Host "The number must be between 1 and 9"
	exit 0
}

for ($i = 0; $i -lt $n; $i++) {
	for ($j = $i; $j -lt $i + $n; $j++) {
		Write-Host -NoNewline "$($j % $n + 1)"
	}
	Write-Host
}
