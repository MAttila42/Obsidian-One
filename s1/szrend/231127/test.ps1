$val = Get-Random -Minimum 1 -Maximum 101

while ($val % 1 -ne 0) {
	$val = Get-Random -Minimum 1 -Maximum 101
	Write-Host $val
}
Write-Host $val
