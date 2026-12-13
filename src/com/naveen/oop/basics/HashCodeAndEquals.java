package com.naveen.oop.basics;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * <b>{@code hashCode()} and {@code equals()}.</b>
 *
 * <ul>
 *   <li>Two references to the same object always have the same hash code.</li>
 *   <li>Without overriding, two objects with equal data usually get different hash codes
 *       (identity-based).</li>
 *   <li>Contract: if {@code a.equals(b)} then {@code a.hashCode() == b.hashCode()}. Override
 *       <i>both</i> together, otherwise hash-based collections such as {@link HashSet} treat
 *       "equal" objects as different.</li>
 * </ul>
 */
public class HashCodeAndEquals {

    /** Does not override hashCode/equals: identity semantics. */
    static class PlainStudent {
        final int id;

        PlainStudent(int id) {
            this.id = id;
        }
    }

    /** Overrides both, based on {@code id}. */
    static class Student {
        final int id;

        Student(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Student)) {
                return false;
            }
            return id == ((Student) o).id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static void main(String[] args) {
        // 1. Same object -> same hash code
        String s1 = "hello";
        String s2 = s1;
        System.out.println("same reference: " + (s1.hashCode() == s2.hashCode()));

        // 2. Equal data, no override -> (almost always) different hash codes
        PlainStudent p1 = new PlainStudent(1);
        PlainStudent p2 = new PlainStudent(1);
        System.out.println("no override: " + p1.hashCode() + " vs " + p2.hashCode()
                + ", equals = " + p1.equals(p2));

        // 3. Equal data, with override -> same hash code and equals() is true
        Student st1 = new Student(1);
        Student st2 = new Student(1);
        System.out.println("with override: " + st1.hashCode() + " vs " + st2.hashCode()
                + ", equals = " + st1.equals(st2));

        // Why it matters: HashSet relies on hashCode + equals to detect duplicates
        Set<PlainStudent> plainSet = new HashSet<>(Set.of(p1, p2));
        Set<Student> studentSet = new HashSet<>(Set.of(st1));
        studentSet.add(st2);
        System.out.println("HashSet size without override: " + plainSet.size()); // 2
        System.out.println("HashSet size with override:    " + studentSet.size()); // 1
    }
}
