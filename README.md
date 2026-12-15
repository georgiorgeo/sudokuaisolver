# Sudoku Solver with Simulated Annealing

University project for the Artificial Intelligence course, Department of Computer Science & Engineering, University of Ioannina.

Solves Sudoku puzzles with **Simulated Annealing (SA)**, a local-search metaheuristic, and measures how often it finds a solution at different difficulty levels.

## How it works

1. The user enters a complete, valid Sudoku grid.
2. A puzzle is created by removing cells:

   | Difficulty | Cells removed |
   |---|---|
   | Easy | 35 |
   | Medium | 45 |
   | Hard | 55 |

3. SA fills the empty cells and minimises the number of rule conflicts:
   - initial temperature T₀ = 10, geometric cooling T ← 0.999·T;
   - a worse state is accepted with probability 1 / (1 + e^(Δ/T)).
4. Each experiment runs **10 times** on the same initial state and reports how many runs reached a valid solution, plus the best result found.

## Structure

| File | Purpose |
|---|---|
| `Main.java` | input, difficulty selection, runs the 10 experiments |
| `Sudoku.java` | grid representation, validity and conflict counting |
| `SA.java` | Simulated Annealing solver |
| `Result.java` | result of one run |
| `input.txt` | sample input grid |
| `reportexc2.pdf` | project report (Greek) |

## Run

```bash
javac *.java
java Main < input.txt
```

## Tech

Java (no external libraries)
