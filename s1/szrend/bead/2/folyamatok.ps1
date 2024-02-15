$processes = "./aktualis.dat"
$startup = "./indulo.dat"

Write-Host $null >> $processes
Write-Host $null >> $startup

function FolyamatStart {
	param ($name)

	if ($name -eq "") {
		exit 1
	}

	if (!(Test-Path $processes) -or (Get-Content $processes).Count -eq 0) {
		$id = 1
	}
	else {
		$id = [Int]((Get-Content $processes | Select-Object -Last 1).Split("`t")[0]) + 1
	}

	$process = "$id`tS`t$name"
	Add-Content $processes $process
}

function FolyamatStop {
	param ($id, $c)
	
	if ($id -eq "") {
		exit 1
	}

	$match = Get-Content $processes | Where-Object { $_.Split("`t")[0] -eq $id }

	if ($null -eq $match) {
		exit 1
	}

	$line = (Get-Content $processes).IndexOf($match) + 1
	$name = $match.Split("`t")[2]

	$head = Get-Content $processes | Select-Object -First ($line - 1)
	$tail = Get-Content $processes | Select-Object -Last ((Get-Content $processes).Count - $line)

	Set-Content $processes $head

	switch ($c) {
		"kill" {
			$process = ""
		}
		default {
			$process = "$id`tT`t$name"
		}
	}

	Set-Content $processes $head
	if ($process -ne "") {
		Add-Content $processes $process
	}
	Add-Content $processes $tail
}

switch ($args[0]) {
	"-startup" {
		Write-Host $null > $processes
		foreach ($process in Get-Content $startup) {
			FolyamatStart $process
		}
	}

	"-start" {
		# if ($args.Count -eq 1) {
		# 	exit 1
		# }

		# # $id = 0
		# if (!(Test-Path $processes) -or (Get-Content $processes).Count -eq 0) {
		# 	$id = 1
		# }
		# else {
		# 	$id = (Get-Content $processes | Select-Object -Last 1).Split("`t")[0] + 1
		# }

		# $process = "$id`tS`t$args[1]"
		# Add-Content $processes $process

		FolyamatStart $args[1]
	}

	"-stop" {
		# if ($args.Count -eq 1) {
		# 	exit 1
		# }

		# $id = $args[1]
		# $match = Get-Content $processes | Where-Object { $_.Split("`t")[0] -eq $id }

		# if ($null -eq $match) {
		# 	exit 1
		# }

		# $line = (Get-Content $processes).IndexOf($match) + 1
		# $name = $match.Split("`t")[2]

		# $head = Get-Content $processes | Select-Object -First ($line - 1)
		# $tail = Get-Content $processes | Select-Object -Last ($processes.Count - $line)

		# Set-Content $processes $head

		# switch ($args[1]) {
		# 	"kill" {
		# 		$process = ""
		# 	}
		# 	default {
		# 		$process = "$id`tT`t$name"
		# 	}
		# }

		# Set-Content $processes $head
		# Add-Content $processes $process
		# Add-Content $processes $tail

		FolyamatStop $args[1] $args[0]
	}

	"-kill" {
		if ($args.Count -eq 1) {
			exit 1
		}

		FolyamatStop $args[1] "kill"
	}

	"-lista" {
		Get-Content $processes
	}
}
