#!/bin/bash

vel=$(expr $RANDOM % 100 + 1)
# echo "$vel"

i=1
until
    echo -n "Szerinted? :"
    read tip
    # i=$(expr $i + 1)
    ((i++)) # így elfogad C syntaxot (csak a BASH)
    [ $tip -eq $vel ]
do
    echo "Nem jó :P"
    if [ $vel -lt $tip ]; then
        echo "Kisebb"
    else
        echo "Nagyobb"
    fi
done

echo "LET'S GOOOOOOOOOOOO"
