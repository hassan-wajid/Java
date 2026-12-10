package com.wajid.algorithms;

import java.util.Comparator;
import java.util.Objects;

/**
 * Stable in-place Insertion Sort for primitive int arrays and generic objects.
 */
public final class InsertionSort {

    private InsertionSort() {
    }

    public static void sort(int[] array) {
        Objects.requireNonNull(array, "Input array must not be null");
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    public static <T extends Comparable<? super T>> void sort(T[] array) {
        sort(array, Comparator.naturalOrder());
    }

    public static <T> void sort(T[] array, Comparator<? super T> comparator) {
        Objects.requireNonNull(array, "Input array must not be null");
        Objects.requireNonNull(comparator, "Comparator must not be null");
        for (int i = 1; i < array.length; i++) {
            T key = array[i];
            int j = i - 1;
            while (j >= 0 && comparator.compare(array[j], key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
}
