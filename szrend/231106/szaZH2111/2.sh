#!/bin/sh

f=""
if [ $# -lt 1 ]; then
	echo -n "Adj meg egy fájlt: "
	read f

elif [ "$1" = "--help" ]; then
	echo "Használat: 2.sh <fájlnév>"
	exit 0
else
	f="$1"
fi

until [ -f $f ]; do
	echo -n "$f nem egy létező fájl. Adj meg egy létezőt: "
	read f
done

sum=0
for i in $(cat $f); do
	if [ $i -gt 10 ]; then
		sum=$(expr $sum + $i)
	fi
done

echo $sum
