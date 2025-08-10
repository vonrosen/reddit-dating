#/bin/bash

currentlog="unset"
for l in $( ls -rt $HOME/rdating*log ); do
    currentlog="$l"
done

if [ "$currentlog" = "unset" ]; then
    echo "No log files found."
else
    echo "Current log file: $currentlog"
    echo "Contents of the log file:"
    tail -f "$currentlog"
fi
