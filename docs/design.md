# Design description

## Core concept

The application needs for training intuitive recognizing patterns of bitwise operations. It's for
mobile workflow for training in free time.

## Levels system

### Unscored

- WarmUp 1 nibble HEX/BIN
- ASCII (?)
    - letters
    - words
    - phrases

### Scored

1. HEX/BIN 2 nibbles
2. Logical operations
    1. 1 nibble BIN (?)
        1. AND
        2. OR
        3. XOR
    2. 2 nibbles BIN
        1. AND
        2. OR
        3. XOR
    3. 2 nibbles HEX
        1. NOT
        2. AND
        3. OR
        4. XOR
    4. 2 nibbles BIN/HEX for all operations (randomly)
3. Shifts
    1. BIN LSH/RSH
    2. HEX LSH/RSH
    3. HEX/BIN LSH/RSH (randomly)
4. Endianess
    1. Little/Big Endian
5. Shift + Endianess
    1. Big Endian LSH/RSH
    2. Little Endian LSH/RSH
    3. Little/Big Endian LSH/RSH (randomly)

## Score system

Score is earn of correct answer to a task. At the beginning of task (when an expression in on the screen) a countdown starts. A correct answer provides an amount of points of remaining seconds. An incorrect answer decrease the timer on 2 seconds. Cancelling task provides 0 points. For achieving next level a user have to earn an explicit (down on text) cumulative amount of points on previous level. Cumulative points earns on each game session.

| Level | Seconds on task | Score to next lvl |
|-------|-----------------|-------------------|
| 1     | 10              | 1000              |

Other levels are not defined yet.
