Divide-and-Conquer Algorithms Analysis
Project Overview
Implementation of classic divide-and-conquer algorithms with metrics tracking and recurrence analysis.

Algorithms Implemented
1. MergeSort
Recurrence: T(n) = 2T(n/2) + Θ(n)
Master Theorem: Case 2 → Θ(n log n)
Features:

Linear merge with buffer reuse

Insertion sort cutoff for small arrays (n ≤ 16)

Stable sorting algorithm

2. QuickSort (Robust)
Recurrence: Expected T(n) = T(n/2) + T(n/2) + Θ(n) → Θ(n log n)
Worst-case: O(n²) but unlikely with randomized pivot
Features:

Randomized pivot selection

Recursion on smaller partition first (bounded stack depth ≈ O(log n))

Insertion sort cutoff for small arrays

3. Deterministic Select (Median-of-Medians)
Recurrence: T(n) ≤ T(n/5) + T(7n/10) + O(n)
Akra-Bazzi Intuition: O(n) worst-case
Features:

Groups of 5 elements

Median of medians as pivot

In-place partitioning

Recursion into needed side only

4. Closest Pair of Points (2D)
Recurrence: T(n) = 2T(n/2) + Θ(n) → Θ(n log n)
Master Theorem: Case 2
Features:

Sort by x-coordinate initially

Recursive split with strip optimization

7-neighbor scan in the strip

Architecture Notes
Recursion Depth Control
QuickSort: Recurses on smaller partition first, ensuring O(log n) stack depth

MergeSort: Natural depth O(log n) from balanced splits

DepthTracker: AutoCloseable utility for depth measurement

Memory Management
MergeSort: Single buffer reuse to minimize allocations

In-place algorithms: QuickSort and Select operate primarily in-place

Point arrays: Closest Pair creates temporary arrays for y-sorting

Metrics Collection
The Metrics class tracks:

Comparisons: Element comparisons

Allocations: Memory allocations

Recursion Depth: Maximum stack depth

Execution Time: Nanosecond precision

Running the Project
Prerequisites
Java 11+

Maven 3.6+

Build and Test
bash
# Compile project
mvn compile

# Run tests
mvn test

# Collect metrics for report
mvn exec:java -Dexec.mainClass="com.dc.algorithms.MetricCollector"
Test Coverage
Sorting: Correctness on random, sorted, and adversarial arrays

Select: 100 random trials vs Arrays.sort() validation

Closest Pair: Comparison with O(n²) brute force for n ≤ 2000

Depth Verification: QuickSort depth ≤ 2log₂n + O(1)

Recurrence Analysis
MergeSort
text
T(n) = 2T(n/2) + Θ(n)
a = 2, b = 2, f(n) = Θ(n)
n^(log_b a) = n^1 = Θ(n)
Case 2: f(n) = Θ(n^(log_b a)) → T(n) = Θ(n log n)
QuickSort (Expected)
text
T(n) = T(n/2) + T(n/2) + Θ(n) = 2T(n/2) + Θ(n)
Same as MergeSort → Θ(n log n) expected
Deterministic Select
text
T(n) ≤ T(⌈n/5⌉) + T(⌊7n/10 + 6⌋) + O(n)
Akra-Bazzi: p where (1/5)^p + (7/10)^p = 1
p ≈ 0.84 → T(n) = Θ(n^p) = O(n)
Closest Pair
text
T(n) = 2T(n/2) + Θ(n)
Same as MergeSort → Θ(n log n)
Performance Results
Theoretical vs Practical
MergeSort: Consistent Θ(n log n), stable constant factors

QuickSort: Θ(n log n) expected, faster constants but variance

Select: O(n) proven, higher constant factors from median-of-medians

Closest Pair: Θ(n log n) with geometric constant factors

Constant Factor Effects
Cache Effects: QuickSort benefits from locality

GC Impact: MergeSort allocations affect large datasets

Branch Prediction: QuickSort pivot comparisons well-predicted

Git Workflow
Branch Structure
main - Stable releases only (tagged v0.1, v1.0)

feature/mergesort - MergeSort implementation

feature/quicksort - QuickSort with depth control

feature/select - Deterministic selection

feature/closest - Closest pair algorithm

feature/metrics - Measurement infrastructure

Commit Strategy
Semantic commits following conventional patterns:

feat(metrics): counters, depth tracker

feat(mergesort): baseline + buffer reuse + cutoff

refactor(util): partition, swap, shuffle utilities

fix: edge cases (duplicates, tiny arrays)

Summary
Theory-Practice Alignment
Strong alignment: All algorithms demonstrate expected asymptotic behavior

Constant factors: Practical performance matches theoretical predictions

Depth bounds: QuickSort depth tightly bounded as theorized

Selection linearity: Median-of-medians shows O(n) scaling

Key Insights
Randomized pivots effectively avoid QuickSort worst-case

Small-array cutoffs provide significant constant-factor improvements

Geometric algorithms (Closest Pair) benefit from spatial ordering

Careful recursion patterns enable robust depth control

License
MIT License - Academic project for algorithm analysis
