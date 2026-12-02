# Advent of Code

My Java solutions for [Advent of Code](https://adventofcode.com/), organized by year and day.

## Structure

```text
AdventOfCode/
├── 2026/
│   └── README.md
├── template/
│   ├── Main.java
│   └── test.txt
├── .gitignore
└── README.md
```

## Getting started

Requires JDK 11 or newer. Each day is an independent Java program with no external dependencies.

### Create Day 1

From the repository root:

```sh
mkdir -p 2026/Day-01
cp template/Main.java template/test.txt 2026/Day-01/
touch 2026/Day-01/input.txt
```

Put a worked example in `test.txt` and your puzzle input in the Git-ignored `input.txt`. Both files start empty.

### Run a day

From the repository root:

```sh
java 2026/Day-01/Main.java --test
java 2026/Day-01/Main.java --input
```

You can also run `java Main.java` from inside the day's folder. The default mode is `--test`, which reads `test.txt`. The `--input` flag reads `input.txt`.

The runner derives the year and day from the folder names. Implement `part1` and `part2` in the day's copy of `Main.java`. The runner prints each result and its elapsed time. Unimplemented parts display `Pending`.

For the next day, repeat the setup with `2026/Day-02`. If you launch a compiled class from IntelliJ, set its run configuration's working directory to the day folder.

## GitHub setup

Create an empty GitHub repository, then run these commands from this folder:

```sh
git init
git add .
git commit -m "Initialize Advent of Code repository"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/AdventOfCode.git
git push -u origin main
```
