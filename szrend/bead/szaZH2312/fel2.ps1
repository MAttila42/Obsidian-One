$sum = 0
foreach ($i in (Get-Process | Sort-Object -Property CPU -Descending | Select-Object -First 5)) {
	$sum += $i.PM
}
Write-Host $sum
