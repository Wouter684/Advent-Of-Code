#!/bin/bash

EXAMPLE=false
DAY=1
YEAR=2026
PART=0
DEBUG=false

usage() {
    echo "Usage: $0 [-e|--example] [-d|--day N] [-y|--year N] [-p|--part N] [--debug]" >&2
    exit 1
}

while [[ $# -gt 0 ]]; do
    case "$1" in
        -e|--example) EXAMPLE=true; shift ;;
        -d|--day)     DAY="${2:?-d requires a value}"; shift 2 ;;
        -y|--year)    YEAR="${2:?-y requires a value}"; shift 2 ;;
        -p|--part)    PART="${2:?-p requires a value}"; shift 2 ;;
        --debug)      DEBUG=true; shift ;;
        *)            echo "Unknown option: $1" >&2; usage ;;
    esac
done

if [[ "$DEBUG" == true ]]; then
    JVM_OPTS=(-Dlog.time=true -Dlog.showLevel=true -Dlog.level=FINEST)
else
    JVM_OPTS=(-Dlog.time=false -Dlog.showLevel=false -Dlog.level=INFO)
fi

java "${JVM_OPTS[@]}" \
    -cp src/main/resources \
    src/main/java/nl/schmeetz/aoc/Starter.java \
    "$EXAMPLE" "$DAY" "$YEAR" "$PART"