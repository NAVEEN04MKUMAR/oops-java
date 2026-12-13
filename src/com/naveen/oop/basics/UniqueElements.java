package com.naveen.oop.basics;

/**
 * <b>Arrays and nested loops:</b> print the elements that occur exactly once.
 *
 * <p>For each element the inner loop counts its occurrences (O(n^2)).
 * A {@code HashMap} of counts would do the same in O(n).
 */
public class UniqueElements {

    public static void main(String[] args) {
        int[] a = {4, 5, 6, 7, 8, 4, 5, 6, 7, 8, 8, 9, 10};

        for (int i = 0; i < a.length; i++) {
            int count = 0;
            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.println(a[i]); // 9, 10
            }
        }
    }
}
