# Divide and Conquer Algorithms — Benchmark and Analysis

This project implements and analyzes several classic **divide-and-conquer algorithms** in Java:
- **Merge Sort**
- **Quick Sort**
- **Median-of-Medians Selection**
- **Closest Pair of Points**
- **Benchmark Driver**

Each algorithm was implemented in its own feature branch and integrated into a main benchmarking suite.  
The goal is to compare **empirical performance (time and recursion depth)** with **theoretical asymptotic analysis**.

---

## Architecture

The benchmarking framework is designed to measure both:
- **Execution time** — using `System.nanoTime()` for fine-grained timing.
- **Recursion depth** — tracked via a static counter incremented/decremented on entry/exit.

Each algorithm accepts parameters controlling **cutoff depth** and **memory allocation**:
- MergeSort uses a **shared auxiliary array** to avoid repeated allocations.
- QuickSort uses **median-of-three partitioning** and switches to insertion sort for small subarrays (cutoff).
- Select uses deterministic **median-of-medians** partitioning to ensure linear worst-case.
- Closest Pair uses a **plane-sweep** divide strategy with recursive depth control via midpoint splitting.

This setup prevents excess memory churn and isolates **algorithmic cost** from JVM garbage collection effects.

---

## Recurrence Analyses

### MergeSort
Recurrence:  
T(n) = 2T(n/2) + Θ(n)  
By the **Master Theorem** (a = 2, b = 2, f(n) = Θ(n)), this yields  
**T(n) = Θ(n log n)**.  
Empirically, runtime grew linearly with n log n, and recursion depth was bounded by log₂ n. Constant factors reflect array-copy overhead.

---

### QuickSort
Recurrence (average):  
T(n) = 2T(n/2) + Θ(n) → **Θ(n log n)**  
Recurrence (worst):  
T(n) = T(n−1) + Θ(n) → **Θ(n²)**  
Using median-of-three pivoting reduces imbalance probability; empirical data closely followed n log n, with mild depth variance. Constant factors arise from pivot comparisons and branch mispredictions.

---

### Median-of-Medians Selection
Recurrence:  
T(n) = T(n/5) + T(7n/10) + Θ(n)  
By **Akra–Bazzi Theorem**,  
**T(n) = Θ(n)**.  
Experimental results confirm near-linear scaling; however, for small n, constant factors are large due to deterministic pivot computation and frequent array partitioning.

---

### Closest Pair of Points
Recurrence:  
T(n) = 2T(n/2) + Θ(n)  
Using Master Theorem ⇒ **Θ(n log n)**.  
Depth grew logarithmically; runtime matched theory, though slight deviations appeared due to cache behavior during the merge (cross-strip scanning).

---

## Empirical Results

### Plots
**(1) Time vs Input Size (n)**  
All n log n algorithms (MergeSort, QuickSort, ClosestPair) exhibited linear-logarithmic growth.  
Select showed near-linear behavior.

**(2) Depth vs Input Size (n)**  
Depth scaled proportionally to log₂ n for divide-balanced algorithms.  
QuickSort showed mild variance due to randomization.

### Constant-Factor Effects
- **Cache locality:** MergeSort and ClosestPair benefited from contiguous access patterns.
- **Garbage Collection:** Negligible, due to reused buffers and limited allocation.
- **Branching / recursion overhead:** Measurable at small n but amortized for large n.
- JVM warm-up causes minor time variance across first runs.

---

## Summary

| Algorithm | Theoretical Complexity | Empirical Growth | Depth Growth | Notes |
|------------|------------------------|------------------|---------------|-------|
| MergeSort | Θ(n log n) | n log n | log n | Excellent match |
| QuickSort | Θ(n log n) avg / Θ(n²) worst | n log n | log n – linear variance | Slight imbalance variance |
| Select | Θ(n) | Linear | log n | Large constants |
| Closest Pair | Θ(n log n) | n log n | log n | Excellent match |

Empirical results **align well with theoretical predictions**, with small constant-factor mismatches mainly explained by **cache locality**, **pivot strategy overhead**, and **JVM optimization latency**.

---

