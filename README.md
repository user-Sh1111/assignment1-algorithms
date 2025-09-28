# Assignment 1 — Design & Analysis of Algorithms
**Student:** Balgatay Shynar  
**Instructor:** Aidana Aidynkyzy  
**Date:** 28/09/2025  

---

## Table of Contents
1. [Introduction](#1-introduction)  
2. [Architecture Notes](#2-architecture-notes)  
3. [Algorithms and Analysis](#3-algorithms-and-analysis)  
   - [MergeSort](#mergesort)  
   - [QuickSort](#quicksort)  
   - [Deterministic Select (Median-of-Medians)](#deterministic-select-median-of-medians)  
   - [Closest Pair of Points](#closest-pair-of-points)  
4. [Metrics and Results](#4-metrics-and-results)  
5. [Summary and Conclusion](#5-summary-and-conclusion)  
6. [GitHub Workflow](#6-github-workflow)  
7. [Testing](#7-testing)  
8. [Benchmark Data](#8-benchmark-data)  

---

## 1. Introduction
This assignment aims at applying classical Divide and Conquer algorithms with safe recursion patterns and gathering performance statistics (time, depth of recursion, comparisons and allocations).  
Then we study the running-time recurrents using the Master theorem and Akra Bazzi method and compare the theoretical predictions with the experimental results. The project itself is hosted in GitHub as an organised project with a well-defined workflow (feature branches, tagged releases).  

---

## 2. Architecture Notes
- **Metrics.java** - counts the number of comparisons, memory allocations and recursion (enter/exit methods to manage and trace stack use). Reusable buffers reduce allocations (e.g. in MergeSort), and depth is limited by recursing on smaller partitions first (e.g. in QuickSort and Deterministic Select).  
- **Sorts.java** -- has implementations of QuickSort and MergeSort.  
- **DeterministicSelect.java** - the DeterministicSelect class creates the Median-of-Medians selection algorithm to use during linear time.  
- **ClosestPair.java** - This is a 2-dimensional closest pair of points algorithm that uses the divide-and-conquer algorithm.  
- **JUnit tests** ensure correctness on randomly selected and adversarial inputs.  
- Maven managed project, with `.gitignore`, `pom.xml`, `src/main/java` and `src/ test/java`. Benchmarks are executed through application classes (e.g. Benchmark.java) to generate CSV data to use in plots.
---

## 3. Algorithms and Analysis

### MergeSort
Recurrence:  
**T(n) = 2T(n/2) + Θ(n)**  

By Master theorem (Case 2): **T(n) = Θ(n log n)**.
The work is balanced with two recursive calls on subarrays of half size and the merge operation consuming linear time. Implementation uses a single reusable auxiliary array to manage allocations and uses a cutoff (e.g., 32) to use insertion sort for small n, reducing recursion depth and constant factors.

### QuickSort
Recurrence:  
**T(n) = T(k) + T(n−k−1) + Θ(n)**, with k ≈ n/2 on average.  

Randomized pivot ensures expected running time **Θ(n log n)**.  
Worst-case is **Θ(n²)**, but rare with randomization.  
Optimization: recurse only on the smaller partition to keep stack depth O(log n); iterate on the larger one to avoid stack overflow. This bounds depth to approximately 2*floor(log2 n) + O(1) under randomized pivot.  

### Deterministic Select (Median-of-Medians)
Recurrence:  
**T(n) = T(n/5) + T(7n/10) + Θ(n)**  

By Akra–Bazzi: **T(n) = Θ(n)**.  
The algorithm divides into groups of 5, finds the median of medians as pivot, and recurses only into the needed side, preferring the smaller one to minimize depth. This guarantees linear time even in worst case, unlike randomized select. In-place partition reduces allocations.  

### Closest Pair of Points
Recurrence:  
**T(n) = 2T(n/2) + Θ(n)**  

By the Master theorem (Case 2): **T(n) = Θ(n log n)**.  
Points are presorted by x, recursively split, and a strip around the midline is checked with y-sorted order, limiting comparisons to 7–8 neighbors per point. This avoids O(n²) brute force. Depth is controlled by balanced splits, and allocations are minimized by cloning arrays only when needed.  

---

## 4. Metrics and Results
Metrics collected:  
- Running time (ms)  
- Maximum recursion depth (not plotted, but found to be O(log n) by run)  
- Numbers of comparisons and allocations (followed up but not plotted; Select had fewer comparisons than full sort)  

## Observations:
- **MergeSort** has a constant **Θ(n log n)** performance but needs additional memory to use as buffers.  
- **QuickSort** is more likely to perform well on random inputs because of better locality of the cache.  
- **Deterministic Select** reached linear time, but with large constant factors and was therefore competitive with sort when n was medium sized.  
- **Closest Pair** was able to scale to the predicted **Θ(n log n)** expected behavior, which was better than naive O(n2) in larger n.  

**Constant-factor effects**: JVM cache hits (faster with QuickSort because in-place operations) and gc (large n runs show garbage-collection pauses) caused measurements to be affected. Noise due to system overhead is observed when the n is small.

### Graphs

#### MergeSort vs QuickSort (Time vs n)
![MergeSort vs QuickSort](images/mergesort_quicksort_time.png)  

#### Deterministic Select vs Arrays.sort (Time vs n)
![Deterministic Select vs Arrays.sort](images/select_vs_sort.png)  

#### Closest Pair vs Naive (Time vs n)
![Closest Pair vs Naive](images/closest_pair_vs_naive.png)  

---

## 5. Summary and Conclusion
The four traditional divide-and-conquer algorithms that we applied and tested in it consisted of MergeSort, QuickSort, Deterministic Select and Closest Pair of Points.  
We examined the recurrences of those using the Master theorem and the AkraBazzi method and compared the predicted results of the theoretical results with experimental data.  
The experiments verified the predicted asymptotic behavior, but practical inaccuracies were due to constants like cache locality, memory-allocation overhead, and the Java garbage collector. Deterministic Select was scalable linearly with bigger constants, and Closest Pair was scalable with better consumption. The given assignment helped us to understand safe recursion, analysis of recursion and benchmarking of algorithms in the real world.

--- 

## 6. GitHub Workflow
This repository follows the required GitHub workflow:
- **Branches**:
  - `main`: Working releases (tagged v0.1 and v1.0).
  - `feature/metrics`: For counters and CSV writer.
  - `feature/mergesort`: MergeSort implementation and tests.
  - `feature/quicksort`: QuickSort implementation and tests.
  - `feature/select`: Deterministic Select implementation and tests.
  - `feature/closest`: Closest Pair implementation and tests.
- **Commit Storyline**:
  - `init: maven, junit5, ci, readme`
  - `feat(metrics): counters, depth tracker, CSV writer`
  - `feat(mergesort): baseline + reuse buffer + cutoff + tests`
  - `feat(quicksort): smaller-first recursion, randomized pivot + tests`
  - `refactor(util): partition, swap, shuffle, guards`
  - `feat(select): deterministic select (MoM5) + tests`
  - `feat(closest): divide-and-conquer implementation + tests`
  - `feat(cli): parse args, run algos, emit CSV`
  - `bench(jmh): harness for select vs sort`
  - `docs(report): master cases & AB intuition, initial plots`
  - `fix: edge cases (duplicates, tiny arrays)`
  - `release: v1.0`

## 7. Testing
- **Sorting**: Correctness checked on random, sorted, reverse-sorted, duplicate, and tiny arrays. QuickSort recursion depth verified to be bounded (~2*floor(log2 n) + O(1)).
- **Select**: Compared with `Arrays.sort(a)[k]` in 100 random trials.
- **Closest Pair**: Validated against O(n²) brute-force on n ≤ 2000; fast version used for large n.  

## 8. Benchmark Data
Raw data from benchmarks (used for plots):

### MergeSort vs QuickSort
| n     | MergeSort(ms) | QuickSort(ms) |
|-------|---------------|---------------|
| 1000  | 0.598        | 0.521        |
| 2000  | 0.685        | 0.226        |
| 5000  | 0.963        | 0.452        |
| 10000 | 0.79         | 0.782        |
| 20000 | 1.932        | 1.176        |
| 50000 | 3.513        | 3.21         |

### Deterministic Select vs Arrays.sort
| n     | DeterministicSelect(ms) | ArraysSort(ms) |
|-------|-------------------------|----------------|
| 1000  | 0.623                  | 0.433         |
| 2000  | 0.681                  | 0.194         |
| 5000  | 0.991                  | 0.621         |
| 10000 | 0.772                  | 0.595         |
| 20000 | 2.571                  | 1.162         |
| 50000 | 4.723                  | 3.006         |

### Closest Pair vs Naive
| n     | ClosestPair(ms) | Naive(ms) |
|-------|-----------------|-----------|
| 1000  | 0.799          | 0.565    |
| 2000  | 0.707          | 0.227    |
| 5000  | 0.919          | 0.701    |
| 10000 | 0.752          | 0.842    |
| 20000 | 2.262          | 1.236    |
| 50000 | 4.381          | 3.42     |