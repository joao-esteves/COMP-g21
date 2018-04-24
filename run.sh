#!/bin/bash

COUNTER=0
while [ $COUNTER -lt $1 ]; do
	printf "\n\n\n\n\n\n"
	java src/Yal2jvm Teste$COUNTER
	let COUNTER=COUNTER+1 
done