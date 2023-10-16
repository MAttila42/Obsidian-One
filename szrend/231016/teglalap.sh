#!/bin/sh

if [ $# -gt 0 ]; then
	sor=$1
fi
while [ "$sor" = "" -o "$(echo $sor | sed "s/[0-9]//g")" != "" ]; do
	echo -n "  HIBA! Kevés paramétert adtál meg. Sorok száma=? : "
	read sor
done
if [ $# -gt 1 ]; then
	oszlop=$2
fi
while [ "$oszlop" = "" -o "$(echo $oszlop | sed "s/[0-9]//g")" != "" ]; do
	echo -n "  HIBA! Kevés paramétert adtál meg. Oszlopok száma=? : "
	read oszlop
done

for i in $(seq $sor); do
	for j in $(seq $oszlop); do
		if [ $i -eq 1 -o $j -eq 1 -o $j -eq $oszlop -o $i -eq $sor ]; then
			echo -n "x"
		else
			echo -n "-"
		fi
	done
	echo
done
