package com.javaInterview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DuplicateFinder {

    /** Returns each value that appears more than once, in order of its first repeat. */
    public static <T> Set<T> findDuplicates(Collection<T> items) {
        Set<T> seen = new LinkedHashSet<>();
        Set<T> duplicates = new LinkedHashSet<>();
        for (T item : items) {
            if (!seen.add(item)) {
                duplicates.add(item);
            }
        }
        return duplicates;
    }

    /** Returns the items with duplicates removed, keeping the original order. */
    public static <T> List<T> removeDuplicates(Collection<T> items) {
        return new ArrayList<>(new LinkedHashSet<>(items));
    }

    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1, 2, 2, 4, 3, 6, 7, 7);

        System.out.println("List: " + integerList);
        System.out.println("Duplicates: " + findDuplicates(integerList));
        System.out.println("List without Duplicates: " + removeDuplicates(integerList));
    }
}
