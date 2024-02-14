do {
	Clear-Host
	Write-Host "1. Date"
	Write-Host "2. Files"
	Write-Host "3. Exit"
	Write-Host

	$mp = Read-Host "Choose"

	switch ($mp) {
		(1) {
			Get-Date
		}
		(2) {
			Get-ChildItem
		}
		(3) {
			Write-Host "Bye!"
		}
		Default {
			Write-Host "Wrong choice!"
		}
	}

	Start-Sleep -Seconds 3
} while ($mp -ne 3);

