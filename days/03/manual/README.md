# Day 3 · manual track

Puzzle: [Advent of Code 2026, day 3](https://adventofcode.com/2026/day/3).
The solution supports part 1. Part 2 is not written yet.

## Language and tools

- Java 25 (Temurin)
- Maven 3.9 or later
- JUnit 5 for the tests

## Build, test and run

All commands are run from the root of the repo.

```sh
# Run the tests
mvn -f days/03/manual/pom.xml test

# Build a runnable jar (also runs the tests)
mvn -f days/03/manual/pom.xml package

# Run part 1 with your own input on stdin
java -jar days/03/manual/target/day03.jar --part 1 < .private/inputs/03.txt
```

With Docker, without a local Java:

```sh
docker build -f days/03/manual/Dockerfile -t advent-day03 .
docker run --rm -i advent-day03 --part 1 < .private/inputs/03.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

The map is parsed into a grid of booleans, wrapped in a small `Forest`
record. A square is given by its top left corner and its size, so every size
from 1 up to the largest that fits is tried at every position, and a square
is counted when all four corners have a tree.
