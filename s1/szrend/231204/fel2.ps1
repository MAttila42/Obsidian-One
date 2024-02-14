param($p)

if ($p -eq "--help") {
	Write-Host "Lottery numbers every week for a year, and the average of them"
}

$sum = 0
for ($i = 1; $i -le 52; $i++) {
	$numbers = @()
	Write-Host -NoNewline "$i.`t"
	for ($j = 0; $j -lt 5; $j++) {
		$number = Get-Random -Minimum 1 -Maximum 91
		while ($numbers -contains $number) {
			$number = Get-Random -Minimum 1 -Maximum 91
		}
		$numbers += $number
		if ($number -lt 10) {
			Write-Host -NoNewline " "
		}
		Write-Host -NoNewline "$number "
		$sum += $number
	}
	Write-Host
}

Write-Host "Average: " ($sum / (52 * 5))
