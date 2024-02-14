ora=`date +%H`
if [ $ora -lt 10 ]; then
	echo -n "Jo reggelt, "
elif [ $ora -gt 17 ]; then
	echo -n "Jo estet, "
else
	echo -n "Jo napot, "
fi
