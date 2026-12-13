# Day 4 · manual track

Puzzle: [Advent of Code 2026, day 4](https://adventofcode.com/2026/day/4).
The solution supports both parts.

## Language and tools

- Java 25 (Temurin)
- Maven 3.9 or later
- JUnit 5 for the tests

## Build, test and run

All commands are run from the root of the repo.

```sh
# Run the tests
mvn -f days/04/manual/pom.xml test

# Build a runnable jar (also runs the tests)
mvn -f days/04/manual/pom.xml package

# Run part 1 or part 2 with your own input on stdin
java -jar days/04/manual/target/day04.jar --part 1 < .private/inputs/04.txt
java -jar days/04/manual/target/day04.jar --part 2 < .private/inputs/04.txt
```

With Docker, without a local Java:

```sh
docker build -f days/04/manual/Dockerfile -t advent-day04 .
docker run --rm -i advent-day04 --part 1 < .private/inputs/04.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

For each barcode the lengths 1, 2, 3 and so on are tried, and the first
length that fits is the answer for that barcode.

To see if a length fits, think of the barcode written in rows of that many
characters. Everything in the same column is printed from the same
instruction, so a column must not hold two different readable colors.
Unreadable positions never cause a conflict.

Part 2 is the same check on a single barcode: all lines of the input joined
into one. Nothing else changes, so `part2` joins the lines and calls the
same method once instead of once per line.

## Getting there

This problem was a bit tricky to understand. My first idea was brute force:
iterate over the lengths and try every combination of colors for each one.
That led me astray for a while, until I saw that the colors never have to be
chosen at all. It is enough to check that no column has a conflict.

That choice paid off in part 2. The barcode there is 20 000 characters and
needs more than a thousand instructions, which brute force could never have
handled. The column check did not need to be changed at all.
