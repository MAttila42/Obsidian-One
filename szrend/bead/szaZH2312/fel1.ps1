if ($args.Count -eq 0) {
	Write-Host "X5TGH1 powershell ZH scriptje, aminek egy vagy két paramétert kell megadni"
	exit 0
}

$p = $args[0]

if ($p -lt 1 -or $p -gt 100) {
	Write-Host "A p paraméternek 1 és 100 között kell lennie"
	exit 1
}

if ($args.Count -eq 1) {
	$q = [Int](Read-Host "Kérem a második paramétert")
	if ($q -lt 1 -or $q -gt 100) {
		Write-Host "A q paraméternek 1 és 100 között kell lennie"
		exit 1
	}
}

$q = $args[1]

$a = 0
$b = 0

$i = 0
while ($i -lt 20) {
	$j = 0
	$random = Get-Random -Minimum 1 -Maximum 101
	while ($j -lt 20 -and $random -lt $p) {
		$random2 = Get-Random -Minimum 1 -Maximum 101
		if ($random2 -lt $q) {
			Write-Host -NoNewline "a"
			$a++
		}
		else {
			Write-Host -NoNewline "b"
			$b++
		}
		$j++
	}
	Write-Host
	$i++
}

Write-Host "a: $a"
Write-Host "b: $b"
