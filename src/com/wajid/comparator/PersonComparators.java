package com.wajid.comparator;

import java.util.Comparator;

/**
 * Factory for full-string and composite Person comparators.
 */
public final class PersonComparators {

    private PersonComparators() {
    }

    public static Comparator<Person> byName() {
        return Comparator.comparing(Person::getName, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Person::getName);
    }

    public static Comparator<Person> byAge() {
        return Comparator.comparingInt(Person::getAge);
    }

    public static Comparator<Person> byNameThenAge() {
        return byName().thenComparingInt(Person::getAge);
    }
}
