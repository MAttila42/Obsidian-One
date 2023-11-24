$x=[Int](Get-Content .\novel.txt)
$x++
Write-Output $x
Write-Output $x | Out-File .\novel.txt
