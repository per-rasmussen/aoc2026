# Day 1 · manual track

Puzzle: [Advent of Code 2026, day 1](https://adventofcode.com/2026/day/1).
The solution suports both parts.

## Language and tools

- Java 25 (Temurin)
- Maven 3.9 or later
- JUnit 5 for the tests

## Build, test and run

All commands are run from the root of the repo.

```sh
# Run the tests
mvn -f days/01/manual/pom.xml test

# Build a runnable jar (also runs the tests)
mvn -f days/01/manual/pom.xml package

# Run part 1 or part 2 with your own input on stdin
java -jar days/01/manual/target/day01.jar --part 1 < .private/inputs/01.txt
java -jar days/01/manual/target/day01.jar --part 2 < .private/inputs/01.txt
```

With Docker, without a local Java:

```sh
docker build -f days/01/manual/Dockerfile -t advent-day01 .
docker run --rm -i advent-day01 --part 1 < .private/inputs/01.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Test data

The tests use my own made up data in `tests/resources/`:

- `testdata.txt`: 25 ids with an unambigous top three.
- `testdata-whitespace.txt`: blank lines and spaces around the numbers.
- `testdata-tie.txt`: three ids with equal counts that all belong in the top three.

## Main idea

The input is split on whitespace and each id is counted in a frequency map.
The entries are sorted by count, the first three are picked and their ids
are multiplied. Part 1 sorts in descending order and part 2 in ascending order.

## Refactoring for part 2

Part 2 turned out simple and clean once the part 1 code was refactored.
Part 1 first did everything in one method. Before writing part 2 I split it
in two helpers: `getFrequencyMap` counts the ids, and
`multiplyFirstThreeSortedBy` sorts the entries with a comparator, takes the
first three and multiplies their ids.

After that the only diffrence between the parts is the comparator: part 1
passes the reversed order and part 2 the natural order. Part 2 became two
lines and needed no new logic.
