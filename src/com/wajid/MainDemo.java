package com.wajid;

import com.wajid.algorithms.HeapSort;
import com.wajid.algorithms.InsertionSort;
import com.wajid.cocomo.CocomoModel;
import com.wajid.comparator.Person;
import com.wajid.comparator.PersonComparators;
import com.wajid.text.WordCounter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Non-interactive CLI showcase for all modules in the repository.
 */
public final class MainDemo {

    private MainDemo() {
    }

    public static void main(String[] args) {
        String[] labels = {"88", "81", "01", "Alice", "Aaron"};
        HeapSort.sort(labels);
        System.out.println("HeapSort strings: " + Arrays.toString(labels));

        int[] nums = {3, -5, 1, 9, 0, 16, 2};
        InsertionSort.sort(nums);
        System.out.println("InsertionSort ints: " + Arrays.toString(nums));

        List<Person> people = new ArrayList<>(List.of(
                new Person(19, "Saqib"),
                new Person(43, "Ramzan"),
                new Person(14, "Ramiz"),
                new Person(17, "Afzal")
        ));
        people.sort(PersonComparators.byNameThenAge());
        System.out.println("Sorted people: " + people);

        String sampleText = "Java powers backend tools; java also works well alongside C++.";
        System.out.println("Occurrences of 'java': " + WordCounter.countOccurrences(sampleText, "java"));
        System.out.println("Occurrences of 'C++': " + WordCounter.countOccurrences(sampleText, "C++"));

        CocomoModel.Estimate est = CocomoModel.estimate(32.0, CocomoModel.ProjectMode.SEMI_DETACHED);
        System.out.println("COCOMO Semi-Detached (32 KLOC): " + est);
    }
}
