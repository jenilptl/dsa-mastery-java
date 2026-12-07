# DSA Mastery — Java

A public, continuously maintained record of my Data Structures & Algorithms preparation, from fundamentals to interview-level problem solving.

**Language:** Java  
**Approach:** Understand the concept → learn the pattern → implement → solve independently → explain complexity → revise.

## What this repository demonstrates
- A structured, topic-wise DSA learning path.
- Java implementations with readable problem-level organization.
- Brute-force reasoning followed by optimized solutions where relevant.
- Time and space complexity analysis.
- Pattern notes, dry runs, edge cases, and revision records.
- Topic-wise and company-tagged interview practice.

## Repository map
| Directory | Purpose |
|---|---|
| `00-fundamentals/` | Complexity, Java DSA syntax, sorting, entry assessment |
| `01-...` to `14-.../` | Main roadmap phases and their problems |
| `15-advanced-structures-optional/` | Optional advanced structures |
| `patterns/` | Reusable algorithmic pattern notes |
| `company-questions/` | Company-asked questions by topic/company |
| `revision/` | Mistake log, revision queue, mixed practice |
| `trackers/` | Problem, weekly, and topic progress logs |
| `templates/` | Reusable templates for new notes and reviews |

## How each problem is documented
Each problem has its own folder containing:
- `README.md` — problem link/source, constraints, examples, and status.
- `approach.md` — brute force, optimized idea, correctness reasoning, and complexity.
- `Solution.java` — my Java implementation and local test harness.

A problem is not considered mastered merely because code was submitted. I aim to explain the approach, prove why it works, discuss complexity, and solve it again without looking at the solution.

## Progress rules
1. Work on one current topic at a time.
2. Learn the concept and patterns before grinding the selected problems.
3. Complete the roadmap's 10 questions and then 2–3 relevant company-asked questions before closing a topic.
4. Track independent solves separately from assisted solves.
5. Revisit mistakes and old topics; do not treat a calendar week as a reason to skip unfinished work.
6. Keep commits honest and meaningful. Commit actual work, not artificial activity.

## Current status
- [ ] Phase 0 — Fundamentals
- [ ] Phase 1 — Arrays & Strings
- [ ] Phase 2 — Hashing
- [ ] Phase 3 — Two Pointers & Sliding Window
- [ ] Phase 4 — Recursion & Backtracking
- [ ] Phase 5 — Binary Search
- [ ] Phase 6 — Linked List
- [ ] Phase 7 — Stacks & Queues
- [ ] Phase 8 — Trees & BST
- [ ] Phase 9 — Heaps / Priority Queue
- [ ] Phase 10 — Graphs
- [ ] Phase 11 — Dynamic Programming
- [ ] Phase 12 — Greedy
- [ ] Phase 13 — Tries
- [ ] Phase 14 — Bit Manipulation
- [ ] Phase 15 — Advanced Structures (optional)

See `ROADMAP.md` and `trackers/` for detailed tracking.

## Running a solution
Each problem is isolated, so duplicate class names across problem folders do not conflict.

```bash
cd 01-arrays-strings/problems/two-sum
javac Solution.java
java Solution
```

## Important note
Problem statements and platform examples belong to their respective owners. This repository contains my own notes and implementations. Add the original problem URL in each problem's README when starting it.
