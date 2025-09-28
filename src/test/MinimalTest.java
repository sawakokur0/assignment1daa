package test;

import main.java.algorithms.QuickSort;
import main.java.algorithms.DeterministicSelect;
import main.java.closestpair.ClosestPair;
import main.java.util.Metrics;
import main.java.util.ArrayUtils;
import main.java.closestpair.Point;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class MinimalTest {

    @Test
    void quickSortDepthBounded() {
        int size = 10000;
        int[] array = ArrayUtils.generateRandomArray(size);

        Metrics metrics = new Metrics();
        QuickSort quickSort = new QuickSort(metrics);
        quickSort.sort(array);

        assertTrue(ArrayUtils.isSorted(array));

        // Critical: verify depth is bounded O(log n)
        int maxExpectedDepth = (int) (2 * (Math.log(size) / Math.log(2)) + 20);
        assertTrue(metrics.getMaxRecursionDepth() <= maxExpectedDepth,
                "QuickSort depth too high: " + metrics.getMaxRecursionDepth());
    }

    @Test
    void selectVsArraysSort() {
        // 100 trials as required
        for (int trial = 0; trial < 100; trial++) {
            int[] array = ArrayUtils.generateRandomArray(1000);
            int[] sortedCopy = Arrays.copyOf(array, array.length);
            Arrays.sort(sortedCopy);

            Metrics metrics = new Metrics();
            DeterministicSelect selector = new DeterministicSelect(metrics);
            int[] arrayCopy = Arrays.copyOf(array, array.length);

            int k = 500; // median
            int result = selector.select(arrayCopy, k);
            assertEquals(sortedCopy[k], result, "Trial " + trial + " failed");
        }
    }

    @Test
    void closestPairSmallN() {
        // Only test small n as required (≤ 2000)
        Point[] points = generateRandomPoints(1000);

        double bruteForceMin = bruteForceClosestPair(points);

        Metrics metrics = new Metrics();
        ClosestPair finder = new ClosestPair(metrics);
        double dcMin = finder.findClosestPair(points);

        assertEquals(bruteForceMin, dcMin, 1e-10);
    }

    private Point[] generateRandomPoints(int n) {
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(Math.random() * 100, Math.random() * 100);
        }
        return points;
    }

    private double bruteForceClosestPair(Point[] points) {
        double minDistance = Double.MAX_VALUE;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double distance = points[i].distanceTo(points[j]);
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
        }
        return minDistance;
    }
}