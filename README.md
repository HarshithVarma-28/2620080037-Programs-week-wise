# LeetCode Java Solutions — Weeks 1–12

This archive contains **all 180 problems** from the `Weekly LeetCode Problems` worksheet in the uploaded `DSA1_LeetCode_Weekly.xlsx` workbook. The original week grouping and order are preserved (12 weeks, 15 problems per week).

## Folder structure

Each week has its own folder (`Week_01` through `Week_12`). Each problem folder is named `LeetCodeNumber-short-title`, for example `1-two-sum`.

Each problem folder contains:
- `Main.java` — standalone runnable Java solution with a sample test in `main`.
- `README.md` — problem details, approach, Windows CMD compile/run commands, captured expected output, and verification note.
- `expected_output.png` — Command Prompt-style image of the captured output.
- `run_output.txt` — raw program output captured during verification.

## Run a solution

Open Command Prompt in the required problem folder and run:

```bat
javac Main.java
java Main
```

Java 8 or newer is recommended. Each source file is independent; compile and run one problem folder at a time.

## Verification scope

All 180 standalone solution classes were compile-checked with `javac` in isolated namespaces and each sample `main` was executed with `java` during archive creation. The README and image outputs are generated from each program's captured standard output. This confirms the included sample run executes; it is not a claim that every possible LeetCode hidden test has been submitted to LeetCode's online judge.

See `PROBLEM_INDEX.md` for the complete ordered inventory.
