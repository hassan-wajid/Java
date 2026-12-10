package com.wajid.comparator;

import java.util.Objects;

/**
 * Immutable person value object used in comparator demonstrations.
 */
public final class Person {

    private final int age;
    private final String name;

    public Person(int age, String name) {
        if (age < 0) {
            throw new IllegalArgumentException("Age must be non-negative: " + age);
        }
        this.age = age;
        this.name = Objects.requireNonNull(name, "Name must not be null").trim();
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Person)) {
            return false;
        }
        Person that = (Person) other;
        return age == that.age && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
