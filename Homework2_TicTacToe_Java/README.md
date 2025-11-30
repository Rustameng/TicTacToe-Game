# Homework 2 — Generalized Tic-Tac-Toe (m×m, k-in-a-row)

In this project I implemented an AI agent for a generalized Tic-Tac-Toe game.  
The board can be any size m×m, and the goal is to get k consecutive marks in a row, column, or diagonal.

For the standard 3×3 case (k=3), the agent plays optimally using Minimax with Alpha-Beta pruning.  
For larger boards, full search becomes too expensive, so I use depth-limited Alpha-Beta search with a domain-specific heuristic evaluation and optional move ordering.

---

## Project Structure

The project follows a standard Java layout:


- `src/` contains the main game logic and AI search code.
- `test/` contains JUnit 5 tests.

---

## Requirements

To run this project you need:
- **Java JDK 17+**
- **IntelliJ IDEA Community** (or any other Java IDE)
- **JUnit 5** for running tests

---

## Running the Game

1. Open the project folder in IntelliJ (**Open**).
2. If IntelliJ asks for an SDK, select your installed JDK.
3. Open and run: `src/tictactoe/Main.java`.

The console asks for:
- `m` (board size; default is 3 if left empty)
- `k` (win length; default is 3 if left empty)
- if `m > 3`:
  - depth limit
  - whether to enable move ordering

The AI always plays **X**, and the user plays **O**.

---

## Running the Tests

Tests do **not** run automatically with `Main.java`; they must be run separately.

### Steps in IntelliJ
1. Mark `test` as a test source root:
   - Right click `test` → **Mark Directory as → Test Sources Root**

2. Add JUnit 5:
   - **File → Project Structure → Libraries → + → From Maven**
   - Add:
     ```
     org.junit.jupiter:junit-jupiter:5.13.4
     ```

3. Run the tests:
   - Right click `BoardTest.java` → Run
   - Right click `SearchTest.java` → Run

All tests pass successfully.

---

## What the Tests Check

### BoardTest
Verifies correctness of game rules:
- `winner()` detects winners correctly.
- `terminal()` returns true when the game ends.
- `utility()` returns correct values (+1 / -1 / 0).

### SearchTest
Verifies correctness of the AI:
- On 3×3, Alpha-Beta and plain Minimax choose the same move.
- On 4×4 k=3, the AI blocks an immediate opponent win.
- On 5×5 k=4, the AI chooses an immediate winning move if available.

---

## Design Summary

### Game Engine
- `Board` is immutable: each move returns a new board.
- `actions()` returns legal moves deterministically in lexicographic order.
- `winner()` checks k-in-a-row in 4 directions (horizontal, vertical, both diagonals).

### Minimax + Alpha-Beta
- Full search on 3×3 guarantees optimal play.
- Alpha-Beta pruning reduces explored nodes.
- Deterministic tie-breaking: smallest `(row, col)` move is chosen when values tie.

### Depth-Limited Search for m>3
- Full search is infeasible for large boards, so depth is limited.
- When depth reaches 0, the board is scored by the heuristic evaluator.

### Heuristic
- Slides k-length windows over all rows/cols/diagonals.
- If a window contains both X and O → score 0 (blocked line).
- Otherwise, score grows as 10^n where n is count of same-player marks.
- Wins/losses are returned as ±1,000,000.

### Move Ordering
- Moves are ordered center-first (closer to board center explored earlier).
- This improves Alpha-Beta pruning efficiency.

---

## Performance Results

`nodes expanded` values were recorded from the **first AI move** when running `Main.java`.

| Board   | Algorithm | Depth | Ordering | Nodes Expanded |
|---------|-----------|-------|----------|----------------|
| 3×3 k=3 | Minimax   | full  | n/a      | 549946         |  
| 3×3 k=3 | AlphaBeta | full  | on       | 11758          |  
| 4×4 k=3 | AlphaBeta | 4     | off      | 3990           |  
| 4×4 k=3 | AlphaBeta | 4     | on       | 769            |  
| 5×5 k=4 | AlphaBeta | 4     | off      | 21788          |  
| 5×5 k=4 | AlphaBeta | 4     | on       | 2571           |  


Notes:
- On 3×3, Alpha-Beta expands far fewer nodes than plain Minimax → pruning gives a large speedup.
- On 4×4 and 5×5, enabling move ordering sharply reduces node expansions.
- Larger boards require depth-limited search to stay computationally manageable.

---

## Local Setup Issues and Fixes

Initially tests were not runnable:
- Cause: `test` folder was not marked as a test root and JUnit was missing.
- Fix: marked `test` as **Test Sources Root** and added **JUnit 5** through Maven.

After this, all tests ran correctly.

---

## Limitations
- For large boards, branching factor is high, so depth limits are necessary.
- The heuristic is simple but reliably detects immediate wins and threats.

