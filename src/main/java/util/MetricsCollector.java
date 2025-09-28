package main.java.util;

import main.java.algorithms.MergeSort;
import main.java.algorithms.QuickSort;
import main.java.algorithms.DeterministicSelect;
import main.java.closestpair.ClosestPair;
import main.java.util.Metrics;
import main.java.util.ArrayUtils;
import main.java.closestpair.Point;

public class MetricsCollector {
    public static void main(String[] args) {
        System.out.println("Algorithm Metrics Collection");
        System.out.println("============================");

        int[] sizes = {100, 1000, 5000, 10000, 50000};

        for (int size : sizes) {
            System.out.println("\nSize: " + size);

            // MergeSort
            Metrics metrics = new Metrics();
            MergeSort mergeSort = new MergeSort(metrics);
            int[] array = ArrayUtils.generateRandomArray(size);
            mergeSort.sort(array);
            System.out.println("MergeSort:    " + metrics);

            // QuickSort
            metrics = new Metrics();
            QuickSort quickSort = new QuickSort(metrics);
            array = ArrayUtils.generateRandomArray(size);
            quickSort.sort(array);
            System.out.println("QuickSort:    " + metrics);

            // Deterministic Select (skip for very large sizes)
            if (size <= 10000) {
                metrics = new Metrics();
                DeterministicSelect select = new DeterministicSelect(metrics);
                array = ArrayUtils.generateRandomArray(size);
                select.select(array, size / 2);
                System.out.println("Select:       " + metrics);
            }

            // Closest Pair (skip for very large sizes)
            if (size <= 5000) {
                metrics = new Metrics();
                ClosestPair closestPair = new ClosestPair(metrics);
                Point[] points = generateRandomPoints(size);
                closestPair.findClosestPair(points);
                System.out.println("ClosestPair:  " + metrics);
            }
        }
    }

    private static Point[] generateRandomPoints(int n) {
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(Math.random() * 1000, Math.random() * 1000);
        }
        return points;
    }
}