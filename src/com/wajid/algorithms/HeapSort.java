package com.wajid.algorithms;

import java.util.Comparator;
import java.util.Objects;

/**
 * In-place Heap Sort supporting Comparable arrays and custom Comparators.
 */
public final class HeapSort {

    private HeapSort() {
    }

    public static <T extends Comparable<? super T>> void sort(T[] array) {
        sort(array, Comparator.naturalOrder());
    }

    public static <T> void sort(T[] array, Comparator<? super T> comparator) {
        Objects.requireNonNull(array, "Input array must not be null");
        Objects.requireNonNull(comparator, "Comparator must not be null");

        int n = array.length;
        if (n < 2) {
            return;
        }

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i, comparator);
        }

        for (int end = n - 1; end > 0; end--) {
            swap(array, 0, end);
            heapify(array, end, 0, comparator);
        }
    }

    private static <T> void heapify(T[] array, int heapSize, int root, Comparator<? super T> comparator) {
        int current = root;
        while (true) {
            int largest = current;
            int left = 2 * current + 1;
            int right = 2 * current + 2;

            if (left < heapSize && comparator.compare(array[left], array[largest]) > 0) {
                largest = left;
            }
            if (right < heapSize && comparator.compare(array[right], array[largest]) > 0) {
                largest = right;
            }
            if (largest == current) {
                break;
            }
            swap(array, current, largest);
            current = largest;
        }
    }

    private static <T> void swap(T[] array, int i, int j) {
        T tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
