#!/bin/bash
cd "$(dirname "$0")"
javac -encoding UTF-8 -d saida src/biblioteca/*.java && java -cp saida biblioteca.Main
