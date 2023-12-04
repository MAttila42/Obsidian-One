param($n)

while ($n -lt 1 -or $n -gt 100) {
	$n = [Int](Read-Host "Provide a number between 1 and 100")
}

Write-Host ("*" * $n)
