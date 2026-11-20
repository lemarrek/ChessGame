#!/usr/bin/env bash

mkdir -p out

javac -d out $(find src -name "*.java") && java -cp out main.Main
