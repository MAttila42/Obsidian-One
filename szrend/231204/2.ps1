param($file = "")

if ($file -eq "--help") {
	Write-Host "Usage: 2.ps1 <filename>"
	exit 0
}

while ($file -eq "" -or !(Test-Path $file)) {
	$file = Read-Host "$file is not an existing file. Provide an existing"
}

$sum = 0
foreach ($i in Get-Content $file) {
	if ($i -gt 10) {
		$sum = $sum + $i
	}
}

Write-Host $sum
