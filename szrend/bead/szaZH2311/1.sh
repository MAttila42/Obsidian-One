#!/bin/sh

n=$1

until [ $(echo $n | grep "[1-7]") ]; do
	echo -n "Hibás paraméter! Kérek egy újat: "
	read n
done

sum=0
for i in $(seq 1 $n); do
	sum=$(expr $sum + $(cat 0$i-*/orak | tail -n 1))
done

echo $(expr $sum / $n)
