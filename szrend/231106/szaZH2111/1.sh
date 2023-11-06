#!/bin/sh

n=$1
if [ $n -lt 1 -o $n -gt 9 ]; then
	echo "A paraméter csak 1 és 9 közötti érték lehet!"
else

for i in $(seq 0 $(expr $n - 1)); do
	for j in $(seq $i $(expr $i + $(expr $n - 1))); do
		echo -n $(expr $j % $n + 1)
	done
	echo
done

fi
