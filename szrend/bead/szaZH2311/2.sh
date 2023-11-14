#!/bin/bash

if [ "$1" = "--help" ]; then
	echo "Random hosszúságú töredezett sor generálása."
fi

for i in $(seq 1 $(expr $RANDOM % $1 + 1)); do
	if [ $(expr $RANDOM % 2) -eq 0 ]; then
		echo -n "*"
	else
		echo -n " "
	fi
done

echo
