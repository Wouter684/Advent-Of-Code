#!/bin/bash

EXAMPLE=false
DAY=1
YEAR=2026
PART=0

while getopts "ed:y:p:" flag
    do
             case "${flag}" in
                    e) EXAMPLE=true;;
                    d) DAY=${OPTARG};;
                    y) YEAR=${OPTARG};;
                    p) PART=${OPTARG};;
             esac
    done
#    echo "Running with args:"
#    echo "- EXAMPLE: $EXAMPLE";
#    echo "- DAY: $DAY";
#    echo "- YEAR: $YEAR";
#    echo "- PART $PART"

java -cp src/main/resources \
    src/main/java/nl/schmeetz/aoc/Starter.java \
    $EXAMPLE $DAY $YEAR $PART