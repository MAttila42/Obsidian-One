param([int]$width)

for ($i = 0; $i -lt $width; $i++) {
	for ($j = 0; $j -lt $width - $i; $j++) {
		Write-Host -NoNewline " "
	}
	for ($j = 0; $j -lt $i * 2 + 1; $j++) {
		Write-Host -NoNewline "+"
	}
	Write-Host
}

for ($i = $width - 2; $i -ge 0; $i--) {
	for ($j = 0; $j -lt $width - $i; $j++) {
		Write-Host -NoNewline " "
	}
	for ($j = 0; $j -lt $i * 2 + 1; $j++) {
		Write-Host -NoNewline "+"
	}
	Write-Host
}
