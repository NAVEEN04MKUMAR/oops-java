package com.naveen.oop.solid.srp;

/** Business rule only: turns marks into a grade. */
public final class GradeCalculator {

    private GradeCalculator() {
    }

    public static String calculateGrade(Student student) {
        int m = student.getMarks();
        if (m >= 90) {
            return "A";
        } else if (m >= 75) {
            return "B";
        } else if (m >= 60) {
            return "C";
        }
        return "F";
    }
}
