param($kapszolo)

$processes = "./aktualis.dat"
$startup = "./indulo.dat"

Write-Host $null >> $processes
Write-Host $null >> $startup

switch ($kapcsolo) {
	"-startup" {  }
}

case $1 in

"-startup")
    for process in $(cat $startup); do
        sh $0 -start $process
    done
    ;;

"-start")
    if [ $# -eq 1 ]; then
        exit 1
    fi

    if [ ! -f $processes -o $(cat $processes | wc -l) -eq 0 ]; then
        pid=1
    else
        pid=$(expr $(cat $processes | cut -f1 | tail -n 1) + 1)
    fi

    echo "$pid\tS\t$2" >>$processes
    ;;

"-stop")
    if [ $# -eq 1 ]; then
        exit 1
    fi

    pid=$2
    match=$(cat $processes | grep -n -w "^$pid")

    if [ "$match" = "" ]; then
        exit 1
    fi

    line=$(echo $match | cut -f1 -d:)
    name=$(echo "$match" | cut -f3)

    head=$(cat $processes | head -n $(expr $line - 1))
    tail=$(cat $processes | tail -n $(expr $(cat $processes | wc -l) - $line))

    echo $head >$processes

    case $3 in
    "")
        process="$(echo "$pid\tT\t$name")\n"
        ;;
    "kill")
        process=""
        ;;
    esac

    echo "$head\n$process$tail" >$processes
    ;;

"-kill")
    if [ $# -eq 1 ]; then
        exit 1
    fi

    sh $0 -stop $2 kill
    ;;

"-lista")
    cat $processes
    ;;

esac
