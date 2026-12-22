# Design description

## Core concept

The application needs for training intuitive recognizing patterns of bitwise operations. It's for
mobile workflow for training in free time.

## Philosophy

Hex/Bin Train is designed to help users develop an intuitive understanding of binary and hexadecimal representations, bitwise operations, shifts, and byte ordering through repetitive practice.

The goal is not to maximize user engagement or keep users coming back. The goal is to develop a skill.

The application provides structured exercises, progressively increasing complexity, and performance statistics that allow users to monitor their improvement.

There are no streaks, artificial retention mechanics, or incentives to practice indefinitely. Once a user has developed sufficient proficiency, the application has fulfilled its purpose.

**The goal is not to keep users training. The goal is to make training unnecessary.**

## Levels system

### Special mode

- ASCII
    - chars and nonprintable
    - words (?)
- Blitz (available after all levels will be unlocked) (?)

### Scored Levels

1. HEX/BIN (2 nibbles)
2. Logical operations BIN (AND, OR, XOR)
3. Logical operations HEX (NOT, AND, OR, XOR)
4. Logical operations BIN/HEX for all operations (random operations and number systems)
5. Shifts BIN LSH/RSH
6. Shifts HEX LSH/RSH
7. Shifts HEX/BIN LSH/RSH (randomly)
8. Endianess Little/Big
9. Shift + Endianess Big Endian LSH/RSH
10. Shift + Endianess Little Endian LSH/RSH
11. Shift + Endianess Little/Big Endian LSH/RSH (randomly)
12. Logical operations HEX with 2 operators (?)
13. Logical operations HEX with 3 operators (?)

## Score system

Score is earn of correct answer to a task. At the beginning of task (when an expression in on the
screen) a countdown starts. A correct answer provides an amount of points of remaining seconds. An
incorrect answer decrease the timer on 2 seconds. Cancelling task provides 0 points. For achieving
next level a user have to earn an explicit (down on text) cumulative amount of points on previous
level. Cumulative points earns on each game session.

| Level | Seconds on task | Score to next lvl |
|-------|-----------------|-------------------|
| 1     | 8               | 1024              |
| 2     | 8               | 1024              |
| 3     | 16              | 2048              |
| 4     | 32              | 4096              |

Other levels are not defined yet.
