$ora = (Get-Date).Hour

if ($ora -lt 10) {
	Write-Host "Jo reggelt!"
}
elseif ($ora -ge 18) {
	Write-Host "Jo estet!"
}
else {
	Write-Host "Jo napot!"
}
