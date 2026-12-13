# Day 5 · manual track

Puzzle: [Advent of Code 2026, day 5](https://adventofcode.com/2026/day/5).
The solution supports both parts.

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

# Run part 1 or part 2 with your own input on stdin
java -jar days/05/manual/target/day05.jar --part 1 < .private/inputs/05.txt
java -jar days/05/manual/target/day05.jar --part 2 < .private/inputs/05.txt
```

With Docker, without a local Java:

```sh
docker build -f days/05/manual/Dockerfile -t advent-day05 .
docker run --rm -i advent-day05 --part 1 < .private/inputs/05.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

Each button is parsed with one regular expresion into a function from the
displayed value to the new value.

The search keeps track of values, not of button sequences. It starts with
the value 0 and works in rounds: every buttton is pressed on every value that
was new in the previus round, and results that have not been seen before
become the new values of the next round. All values seen along the way are
colected in a set, and the answer is the sum of the set.

Part 1 stops after three rounds. Part 2 goes on untill a round gives nothing
new. A press that would give more than four digits leaves the value as it
was, so there are at most 10 000 values and the search always ends.

## From brute force to rounds

Part 1 was first solved with brute force over all permutations of presses:
every sequence of zero to three buttons was built and evaluated from 0.
That was simple and enough for three presses.

It could not be kept for part 2. With any number of presses there is no end
to the sequenses, so they can not be listed. The values are limitted, though,
and that is why the search was rewriten to follow values instead. Part 1
now uses the same search with a limit of three rounds, and the brute force
code was removed.
