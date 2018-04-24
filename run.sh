#!/bin/bash

COUNTER=0
while [ $COUNTER -lt $1 ]; do
	printf "\n\n\n\n\n\n"
	printf "_________________________________"
	java src/Yal2jvm teste$COUNTER
	let COUNTER=COUNTER+1 
done