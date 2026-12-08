# Day 3 · manual track

Puzzle: [Advent of Code 2026, day 3](https://adventofcode.com/2026/day/3).
The solution supports both parts.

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

# Run part 1 or part 2 with your own input on stdin
java -jar days/03/manual/target/day03.jar --part 1 < .private/inputs/03.txt
java -jar days/03/manual/target/day03.jar --part 2 < .private/inputs/03.txt
```

With Docker, without a local Java:

```sh
docker build -f days/03/manual/Dockerfile -t advent-day03 .
docker run --rm -i advent-day03 --part 1 < .private/inputs/03.txt
```

The program reads input from stdin, writes the answer to stdout and errors to stderr.

## Main idea

The map is parsed into a grid of booleans, wrapped in a small `Forest`
record. A square is described by the grid-aligned box around it: the top
left corner and the size. Every size from 1 up to the largest that fits is
tried at every position.

In part 1 the square is the box itself, so it is counted when all four box
corners have a tree.

In part 2 a rotated square still fits in exactly one box, with one corner on
each side of it. How much it is rotated is a single number, the offset: how
far its top corner sits from the top left corner of the box. For a box of
size `s` the offsets 0 to `s - 1` give `s` different squares, and offset 0 is
the aligned square from part 1.

## One loop for both parts

Both parts use the same loop over size and position. The only diffrence is
the largest offset that is tried for a given size: always 0 in part 1 and
`size - 1` in part 2. That rule is passed in as a function, so `part1` and
`part2` are one line each.

Since every square has exactly one box and one offset, no square is counted
twice.
