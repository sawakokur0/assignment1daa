package main.java.util;

public class Metrics {
    private long comparisons;
    private long allocations;
    private int maxRecursionDepth;
    private int currentDepth;
    private long startTime;
    private long executionTime;

    public Metrics() {
        reset();
    }

    public void reset() {
        comparisons = 0;
        allocations = 0;
        maxRecursionDepth = 0;
        currentDepth = 0;
        executionTime = 0;
    }

    public void incrementComparisons() {
        comparisons++;
    }

    public void incrementComparisons(long count) {
        comparisons += count;
    }

    public void incrementAllocations(long count) {
        allocations += count;
    }

    public void enterRecursion() {
        currentDepth++;
        maxRecursionDepth = Math.max(maxRecursionDepth, currentDepth);
    }

    public void exitRecursion() {
        if (currentDepth > 0) currentDepth--;
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        executionTime = System.nanoTime() - startTime;
    }

    // Getters
    public long getComparisons() { return comparisons; }
    public long getAllocations() { return allocations; }
    public int getMaxRecursionDepth() { return maxRecursionDepth; }
    public int getCurrentDepth() { return currentDepth; }
    public long getExecutionTime() { return executionTime; }

    @Override
    public String toString() {
        return String.format(
                "Metrics{comparisons=%d, allocations=%d, maxDepth=%d, time=%.3fms}",
                comparisons, allocations, maxRecursionDepth, executionTime / 1_000_000.0
        );
    }
}