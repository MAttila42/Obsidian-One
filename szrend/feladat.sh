#!/bin/sh

echo -n "Mi a neved? "
read nev
echo -n "Hány éves vagy? "
read kor

echo "Szia $nev! `expr $kor + 3` évesen fogod megszerezni a BSc-s diplomádat."
