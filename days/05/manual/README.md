# Day 5 · manual track

Puzzle: [Advent of Code 2026, day 5](https://adventofcode.com/2026/day/5).
The solution supports part 1. Part 2 is not written yet.

## Language and tools

- Java 25 (Temurin)
- Maven 3.9 or later
- JUnit 5 for the tests

## Build, test and run

All commands are run from the root of the repo.

```sh
# Run the tests
mvn -f days/05/manual/pom.xml test

# Build a runnable jar (also runs the tests)
mvn -f days/05/manual/pom.xml package

# Run part 1 with your own input on stdin
java -jar days/05/manual/target/day05.jar --part 1 < .private/inputs/05.txt
```

With Docker, without a local Java:

```sh
docker build -f days/05/manual/Dockerfile -t advent-day05 .
docker run --rm -i advent-day05 --part 1 < .private/inputs/05.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

Each button is parsed with one regular expression into a function from the
displayed value to the new value. A sequence of presses is then just the
functions chained together.

Part 1 is solved with brute force over all permutations of presses: every
sequence of zero to three buttons is built, each one is evaluated starting
from 0, and the results are collected in a set so that every value is
counted once. The answer is the sum of the set.
