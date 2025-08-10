#/bin/bash

kill `ps -ef |fgrep rdating |fgrep -v grep |awk '{ print $2 }'`
