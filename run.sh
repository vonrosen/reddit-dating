#!/bin/bash

app=rdating
timestamp=$(date +%s)
logfile="$app-$timestamp.log"

export $(cat .env | xargs)

gradle bootRun &>"$HOME/$logfile" &
