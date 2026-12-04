# Day 2 · manual track

Puzzle: [Advent of Code 2026, day 2](https://adventofcode.com/2026/day/2).
The solution supports part 1. Part 2 is not written yet.

## Language and tools

- Java 25 (Temurin)
- Maven 3.9 or later
- JUnit 5 for the tests

## Build, test and run

All commands are run from the root of the repo.

```sh
# Run the tests
mvn -f days/02/manual/pom.xml test

# Build a runnable jar (also runs the tests)
mvn -f days/02/manual/pom.xml package

# Run part 1 with your own input on stdin
java -jar days/02/manual/target/day02.jar --part 1 < .private/inputs/02.txt
```

With Docker, without a local Java:

```sh
docker build -f days/02/manual/Dockerfile -t advent-day02 .
docker run --rm -i advent-day02 --part 1 < .private/inputs/02.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

The distance between two colors only depends on which color the robot stands
on and which it goes to. All 36 combinations are written out in a 6 x 6 table,
and each letter in the program is one lookup that is added to the total.
