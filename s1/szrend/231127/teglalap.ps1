param([int]$row, [int]$col)
	
for ($i = 0; $i -lt $row; $i++) {
	for ($j = 0; $j -lt $col; $j++) {
		if ($j -eq 0 -or $j -eq $col - 1) {
			Write-Host -NoNewline "+"
		}
		else {
			Write-Host -NoNewline "-"
		}
	}
	Write-Host
}
