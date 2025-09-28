package main.java.algorithms;

import main.java.util.Metrics;
import main.java.util.DepthTracker;
import main.java.util.ArrayUtils;
import java.util.Random;

public class QuickSort {
    private final Metrics metrics;
    private final Random random;

    public QuickSort(Metrics metrics) {
        this.metrics = metrics;
        this.random = new Random();
    }

    public void sort(int[] array) {
        metrics.startTimer();
        sort(array, 0, array.length - 1);
        metrics.stopTimer();
    }

    private void sort(int[] array, int left, int right) {
        try (DepthTracker tracker = new DepthTracker(metrics)) {
            while (left < right) {
                if (right - left < 16) {
                    insertionSort(array, left, right);
                    return;
                }

                int pivotIndex = partition(array, left, right);

                // Recurse on smaller partition, iterate on larger
                if (pivotIndex - left < right - pivotIndex) {
                    sort(array, left, pivotIndex - 1);
                    left = pivotIndex + 1;
                } else {
                    sort(array, pivotIndex + 1, right);
                    right = pivotIndex - 1;
                }
            }
        }
    }

    private int partition(int[] array, int left, int right) {
        int pivotIndex = left + random.nextInt(right - left + 1);
        ArrayUtils.swap(array, pivotIndex, right);
        int pivot = array[right];

        int i = left - 1;
        for (int j = left; j < right; j++) {
            metrics.incrementComparisons();
            if (array[j] <= pivot) {
                i++;
                ArrayUtils.swap(array, i, j);
            }
        }

        ArrayUtils.swap(array, i + 1, right);
        return i + 1;
    }

    private void insertionSort(int[] array, int left, int right) {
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
    }
}