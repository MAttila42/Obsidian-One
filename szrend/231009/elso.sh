#!/bin/sh

ora=`date +%H`
if [ $ora -lt 10 ]; then
    echo "Jó reggelt!"
elif [ $ora -gt 17 ]; then
    echo "Jó estét!"
else
    echo "Jó napot!"
fi

if [ $1 -lt $2 ]; then
    echo "KISEBB"
else
    echo "NAGYOBB"
fi

case $1 in
    2)
        echo "KETTO"
        ;;
    3)
        echo "HAROM"
        ;;
    4)
        echo "NEGY"
        ;;
    5)
        echo "OT"
        ;;
    9)
        echo "KILENC"
        ;;
    *)
        echo "NEMTUDOM"
        ;;
esac

for e in $*
do
    echo "foreach - $e"
done

for i in `seq 2 3 12`
do
    echo "for - $i"
done

i=2
while [ $i -le 12 ]; do
    echo "while - $i"
    i=`expr $i + 3`
done

i=2
until [ ! $i -le 12 ]; do
    echo "until - $i"
    i=`expr $i + 3`
done

i=10
while
    echo "dowhile - $i"
[ $i -le 8 ]; do
    i=`expr $i + 3`
done

i=10
until
    echo "repeatuntil - $i"
[ ! $i -le 8 ]; do
    i=`expr $i + 3`
done
