package main.java.algorithms;

import main.java.util.Metrics;
import main.java.util.DepthTracker;

public class MergeSort {
    private static final int INSERTION_SORT_CUTOFF = 16;
    private final Metrics metrics;

    public MergeSort(Metrics metrics) {
        this.metrics = metrics;
    }

    public void sort(int[] array) {
        metrics.startTimer();
        int[] buffer = new int[array.length];
        sort(array, 0, array.length - 1, buffer);
        metrics.stopTimer();
    }

    private void sort(int[] array, int left, int right, int[] buffer) {
        try (DepthTracker tracker = new DepthTracker(metrics)) {
            if (right - left + 1 <= INSERTION_SORT_CUTOFF) {
                insertionSort(array, left, right);
                return;
            }

            int mid = left + (right - left) / 2;
            sort(array, left, mid, buffer);
            sort(array, mid + 1, right, buffer);
            merge(array, left, mid, right, buffer);
        }
    }

    private void merge(int[] array, int left, int mid, int right, int[] buffer) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        metrics.incrementAllocations(right - left + 1);

        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            metrics.incrementComparisons();
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }

        while (i <= mid) {
            array[k++] = buffer[i++];
        }

        while (j <= right) {
            array[k++] = buffer[j++];
        }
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