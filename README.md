# CpE 211 – Data Structures and Algorithms

## Lab 1 – Arrays and Complexity Basics

**Course:** CpE 211 – Data Structures and Algorithms
**Program:** Computer Engineering
**Institution:** Cor Jesu College – College of Engineering
**Instructor:** Engr. Jamie Eduardo Rosal, MSCpE
**Deliverable:** `ScoreArrayManager.java`

---

## How to Run

```powershell
javac ScoreArrayManager.java
java ScoreArrayManager
```

**Requirements:** JDK 8+. The class contains its own `main` test harness.

---

## Scenario

A class adviser maintains a fixed-size list of quiz scores and needs to inspect or update a score by position.

## Implementation – `ScoreArrayManager`

Fixed-size `int[] scores` with `capacity` and active `size` fields.

| Method | Behavior | Cost |
|---|---|---|
| `display()` | Prints the array, active size, and cost | O(n) |
| `getScore(int index)` | Returns score at position; rejects out-of-bounds | O(1) |
| `updateScore(int index, int value)` | Overwrites a score by position | O(1) |
| `insertAt(int index, int value)` | Shifts elements right, then inserts | O(n) |
| `deleteAt(int index)` | Shifts elements left to fill the gap | O(n) |

### Manual Trace

**Operation:** `insertAt(1, 88)` into `[72, 90, 84, 0, 0]` (active size = 3).

```
Step 0 (before): [72, 90, 84, 0, 0]   size = 3
Step 1: shift index 2 -> 3            [72, 90, 0, 84, 0]   84 moved right
Step 2: shift index 1 -> 2            [72, 0, 90, 84, 0]   90 moved right
Step 3: write 88 at index 1           [72, 88, 90, 84, 0]  size = 4
```

### Test-Evidence Table

| Test | Input / action | Expected | Actual result |
|---|---|---|---|
| Access first index | `getScore(0)` | 72, O(1) | 72, O(1) |
| Access last valid index | `getScore(2)` | 84, O(1) | 84, O(1) |
| Access invalid index | `getScore(5)` | Error | `[Error] Access failed: Index 5 out of active bounds.` |
| Middle insert | `insertAt(1, 88)` | `[72, 88, 90, 84, 0]` | Same |
| Front insert | `insertAt(0, 99)` | All shift right, `[99, 72, 88, 90, 84]` | Same |
| Update | `updateScore(1, 75)` | `[99, 75, 88, 90, 84]` | Same |
| Delete final active | `deleteAt(4)` | `[99, 75, 88, 90, 0]` | Same |
| Reject invalid index | `insertAt(-1, 50)`, `insertAt(10, 50)` | Error | `[Error] ... out of bounds.` |
| Reject full array | `insertAt(5, 105)` when size = 5 | Error | `[Error] Insert failed: Array is full.` |

### Sample Console Log

```
--- Initial State ---
Scores: [72, 90, 84, 0, 0] | Active Size: 3 | Cost: O(n)

--- Test 1: Access first and last valid indexes ---
Accessed index 0 = 72 | Cost: O(1)
Accessed index 2 = 84 | Cost: O(1)
[Error] Access failed: Index 5 out of active bounds.
Scores: [72, 90, 84, 0, 0] | Active Size: 3 | Cost: O(n)

--- Test 2: Insert 88 at index 1 (middle) ---
Inserted 88 at index 1 | Cost: O(n)
Scores: [72, 88, 90, 84, 0] | Active Size: 4 | Cost: O(n)

--- Test 3: Insert 99 at index 0 (front, all shift right) ---
Inserted 99 at index 0 | Cost: O(n)
Scores: [99, 72, 88, 90, 84] | Active Size: 5 | Cost: O(n)

--- Test 6: Reject invalid index and full array ---
[Error] Insert failed: Index -1 out of bounds.
[Error] Insert failed: Index 10 out of bounds.
[Error] Update failed: Index 99 out of active bounds.
Inserted 95 at index 3 | Cost: O(n)
[Error] Insert failed: Array is full.
Scores: [99, 75, 88, 95, 90] | Active Size: 5 | Cost: O(n)
```

---

## Complexity Summary

| Operation | Best | Worst |
|---|---|---|
| Array access `arr[i]` | O(1) | O(1) |
| Array update | O(1) | O(1) |
| Insert at middle/front | O(1) | O(n) |
| Delete from middle/front | O(1) | O(n) |
| Display array | O(n) | O(n) |

---

## Viva Question – Lab 1

**Q: Why is `arr[index]` O(1), while inserting at index 0 is O(n)?**

Arrays store elements contiguously in memory. The address of any element is computed directly as `base address + index × element size`, so `arr[index]` needs a single arithmetic step — O(1). Inserting at index 0 is O(n) because every active element must first be shifted right by one slot to open a gap, so the work grows with the number of elements.

---

## AI-Use Declaration

The guided OpenCode workflow in the lab was followed:

1. **Plan:** described the data (fixed-size `int[]`), required operations, and expected output before prompting.
2. **Ask:** requested pseudocode/explanation before any final code.
3. **Inspect:** reviewed every loop, bounds condition, and shift operation chosen.
4. **Test:** ran normal and edge cases independently.
5. **Document:** this report records the process.

| Item | Record |
|---|---|
| Model used | OpenCode (instructor-approved agentic-AI workflow) |
| Prompt used | "Act as a Java tutor. Help me design pseudocode for Arrays and Complexity Basics. Do not write full code until I explain the algorithm back to you." |
| Suggestion adopted | Explicit bounds checks before shift operations; cost annotations in output; `getScore` accessor for the access test case |
| Suggestion rejected | none (all suggestions verified by running and tracing output) |
| Verification | Every method run in `main`, manual trace above matches actual console output |

---

## AI Collaboration Statement

This lab report and code repository were developed using an AI-assisted workflow. Generative AI was used to assist in structuring pseudocode, formatting execution traces, and organizing documentation. The final logic, bounds checking, and complexity analyses were verified and executed by the student in compliance with CpE 211 course policies.
