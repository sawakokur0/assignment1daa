package main.java.algorithms;

import main.java.util.Metrics;
import main.java.util.DepthTracker;
import main.java.util.ArrayUtils;
import java.util.Arrays;

public class DeterministicSelect {
    private final Metrics metrics;

    public DeterministicSelect(Metrics metrics) {
        this.metrics = metrics;
    }

    public int select(int[] array, int k) {
        metrics.startTimer();
        int result = select(array, 0, array.length - 1, k);
        metrics.stopTimer();
        return result;
    }

    private int select(int[] array, int left, int right, int k) {
        try (DepthTracker tracker = new DepthTracker(metrics)) {
            if (left == right) {
                return array[left];
            }

            int pivotIndex = pivot(array, left, right);
            pivotIndex = partition(array, left, right, pivotIndex);

            if (k == pivotIndex) {
                return array[k];
            } else if (k < pivotIndex) {
                return select(array, left, pivotIndex - 1, k);
            } else {
                return select(array, pivotIndex + 1, right, k);
            }
        }
    }

    private int pivot(int[] array, int left, int right) {
        int n = right - left + 1;
        if (n <= 5) {
            return medianOfSmallArray(array, left, right);
        }

        // Group into n/5 groups of 5
        for (int i = left; i <= right; i += 5) {
            int groupRight = Math.min(i + 4, right);
            int medianIndex = medianOfSmallArray(array, i, groupRight);

            // Move median to front
            ArrayUtils.swap(array, medianIndex, left + (i - left) / 5);
        }

        // Recursively find median of medians
        int medianCount = (n + 4) / 5;
        return select(array, left, left + medianCount - 1, left + medianCount / 2);
    }

    private int medianOfSmallArray(int[] array, int left, int right) {
        // Simple insertion sort for small arrays
        for (int i = left + 1; i <= right; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= left) {
                metrics.incrementComparisons();
                if (array[j] > key) {
                    array[j + 1] = array[j];
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
        }

        return left + (right - left) / 2;
    }

    private int partition(int[] array, int left, int right, int pivotIndex) {
        int pivotValue = array[pivotIndex];
        ArrayUtils.swap(array, pivotIndex, right);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            metrics.incrementComparisons();
            if (array[i] < pivotValue) {
                ArrayUtils.swap(array, storeIndex, i);
                storeIndex++;
            }
        }

        ArrayUtils.swap(array, right, storeIndex);
        return storeIndex;
    }
}