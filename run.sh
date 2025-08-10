#!/bin/bash

app=rdating
timestamp=$(date +%s)
logfile="$app-$timestamp.log"

export $(cat .env | xargs -0 echo)

gradle bootRun &>"$HOME/$logfile" &
