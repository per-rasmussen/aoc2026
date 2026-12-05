# Day 2 · manual track

Puzzle: [Advent of Code 2026, day 2](https://adventofcode.com/2026/day/2).
The solution supports both parts.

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

# Run part 1 or part 2 with your own input on stdin
java -jar days/02/manual/target/day02.jar --part 1 < .private/inputs/02.txt
java -jar days/02/manual/target/day02.jar --part 2 < .private/inputs/02.txt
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

Part 2 uses the same table. The letters are counted per color, and for each
step the color with cards left that gives the longest move is picked. That
gives a reordered program, and the distance is then calculated exactly as in
part 1.

## Refactoring

This problem took some time. The first working solution for part 2 felt
messy: one long method counted the cards, picked the order and added up the
distance, all at once.

It was followed by a large refactoring. The method was split into
`countCards`, `reorder`, `furthestAvailableColor` and `totalDistance`.
`totalDistance` is shared by both parts, so the only diffrence between them
is that part 2 reorders the program first. Both `part1` and `part2` are now
one line each.
