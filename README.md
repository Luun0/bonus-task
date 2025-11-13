# Edge Removal from MST 

This is a simple Java project that shows how to:
- Build a **Minimum Spanning Tree (MST)** using **Kruskal’s algorithm**
- Remove one edge from the MST
- See how the graph splits into components
- Find the **best edge** to reconnect the tree
- Show the new MST after fixing it

This task demonstrates both **MST construction** and **edge replacement** when an MST edge is removed.

---

## Project Structure
```
bonus-task/
├─ src/
│  ├─ Edge.java
│  ├─ DSU.java
│  ├─ Graph.java
│  └─ Main.java
└─ README.md
```
- **Edge.java** — defines the edge structure
- **DSU.java** — simple Disjoint Set Union (used in Kruskal)
- **Graph.java** — builds MST, finds components, replacement edges
- **Main.java** — runs everything and prints results

---

## How to Run


Open a terminal in the project folder and run:
```bash
# compile all .java files into folder 'out'
javac -d out src/main/java/org/example/*.java

# run the program
java -cp out org.example.Main
```
---
## What Happens in the Program
- A demo graph (7 vertices, 11 edges) is created in the code.
-  program builds its MST using Kruskal’s algorithm.
- removes one MST edge (the heaviest one).
 - shows which components remain.
 - It finds the lightest edge that reconnects the two parts.
- Fally, it prints the new MST after the replacement.

--- 

## Example Output
```
=== Edge Removal from MST — simple demo ===
Graph: n=7, m=11
All edges:
  id=1 (0-1) w=7
  id=2 (0-3) w=5
  id=3 (1-2) w=8
  id=4 (1-3) w=9
  id=5 (1-4) w=7
  id=6 (2-4) w=5
  id=7 (3-4) w=15
  id=8 (3-5) w=6
  id=9 (4-5) w=8
  id=10 (4-6) w=9
  id=11 (5-6) w=11

MST (Kruskal) — edges:
  id=2 (0-3) w=5
  id=6 (2-4) w=5
  id=8 (3-5) w=6
  id=1 (0-1) w=7
  id=5 (1-4) w=7
  id=10 (4-6) w=9
MST total weight = 39

Removed edge: id=10 (4-6) w=9

Component labels after removal:
  0: 0
  1: 0
  2: 0
  3: 0
  4: 0
  5: 0
  6: 1

Replacement edge found: id=11 (5-6) w=11

New MST edges:
  id=1 (0-1) w=7
  id=2 (0-3) w=5
  id=5 (1-4) w=7
  id=6 (2-4) w=5
  id=8 (3-5) w=6
  id=11 (5-6) w=11
New total weight = 41

Edge added for restoration: id=11 (5-6) w=11
=== End ===
```
---
## Simple Explanation

When you remove one edge from the MST, the tree breaks into two components.
To fix it, you just find the cheapest edge that connects a vertex from one part to a vertex from the other.
That’s your replacement edge — and the tree becomes an MST again.