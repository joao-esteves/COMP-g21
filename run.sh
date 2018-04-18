#!/bin/bash

cd src
jjtree yal2jvm.jjt
javacc yal2jvm.jj
cd ..
javac -d bin/ -cp src src/*.java
java -cp bin Yal2jvm exemple.yal
